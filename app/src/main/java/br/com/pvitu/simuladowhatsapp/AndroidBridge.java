package br.com.pvitu.simuladowhatsapp;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

/**
 * Métodos que o JavaScript das páginas pode chamar com window.AndroidBridge.
 * Cada método público com @JavascriptInterface vira uma função no JS.
 *
 * Os métodos rodam numa thread do WebView, por isso tudo que mexe na tela
 * é enviado para a thread principal com runOnUiThread.
 */
public class AndroidBridge {

    private final Activity activity;

    public AndroidBridge(Activity activity) {
        this.activity = activity;
    }

    /** Abre a tela "Compartilhar" do Android com o texto (ex.: relatório de erros). */
    @JavascriptInterface
    public void shareText(String text, String title) {
        activity.runOnUiThread(() -> {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, title);
            send.putExtra(Intent.EXTRA_TEXT, text);
            activity.startActivity(Intent.createChooser(send, title));
        });
    }

    /** Copia o texto para a área de transferência. */
    @JavascriptInterface
    public void copyText(String text) {
        activity.runOnUiThread(() -> {
            ClipboardManager clipboard =
                    (ClipboardManager) activity.getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("simulado", text));
            Toast.makeText(activity, "Copiado", Toast.LENGTH_SHORT).show();
        });
    }
}
