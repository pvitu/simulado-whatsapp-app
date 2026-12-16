# Simulado WhatsApp · Certificação Meta (Implementação Técnica)

App Android com o **guia de estudo** e o **simulado de 60 questões** para o exame
Meta Certified WhatsApp Business Technical Implementation. Funciona offline.

Desenvolvido por **Paulo Vitor Temoteo Araújo** · [GitHub](https://github.com/pvitu) · [LinkedIn](https://www.linkedin.com/in/pvitu/)

## Como baixar o APK
1. Abra a aba **Releases** deste repositório (ou **Actions → último build → Artifacts**).
2. Baixe o arquivo `SimuladoWhatsApp-vN.apk` no celular.
3. Abra o arquivo e permita "instalar apps desconhecidos" para o navegador/gerenciador de arquivos.

Cada `push` na branch `main` gera um APK novo automaticamente (`.github/workflows/build-apk.yml`).

## Como o app é feito
```
app/src/main/
├── AndroidManifest.xml
├── assets/www/            ← conteúdo (HTML, CSS e JavaScript)
│   ├── index.html         ← tela inicial
│   ├── guia.html          ← guia de estudo
│   ├── resumos.html       ← resumos, temas que caíram e perguntas rápidas
│   └── simulado.html      ← simulado, flashcards e relatório de erros
├── java/br/com/pvitu/simuladowhatsapp/
│   ├── MainActivity.java  ← WebView que mostra as páginas
│   └── AndroidBridge.java ← funções Java chamadas pelo JavaScript (compartilhar/copiar)
└── res/                   ← ícone, cores, tema e nome do app
```

- **WebView + WebViewAssetLoader**: as páginas ficam em `assets/` e são servidas num endereço
  `https://appassets.androidplatform.net/...`, então o `localStorage` funciona e o progresso fica salvo.
- **@JavascriptInterface**: `AndroidBridge.shareText()` abre a tela de compartilhar do Android
  com o relatório de erros; `copyText()` copia para a área de transferência.
- **Botão voltar**: `OnBackPressedCallback` volta a página antes de fechar o app.

## Para alterar o conteúdo
Edite os arquivos em `app/src/main/assets/www/` e faça commit. O GitHub gera um novo APK.
