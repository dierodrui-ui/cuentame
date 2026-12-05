package es.chipmedia.cuentame;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;

/**
 * Cuéntame para Android TV: el juego entero vive en assets/index.html
 * y se muestra a pantalla completa en un WebView, sin navegador.
 */
public class MainActivity extends Activity {

    private WebView web;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // La tele no se apaga mientras se juega
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false); // música de fondo sin pulsar nada antes
        web.addJavascriptInterface(this, "Android");
        web.setBackgroundColor(Color.parseColor("#13968C"));
        setContentView(web);
        web.requestFocus();
        web.loadUrl("file:///android_asset/index.html");
    }

    /** Botón Atrás del mando: el juego decide (cerrar ventanas, volver al menú…). */
    @Override
    public void onBackPressed() {
        web.evaluateJavascript("window.cuentameBack ? window.cuentameBack() : Android.exit()", null);
    }

    /** Llamado desde la portada del juego para salir de la app. */
    @JavascriptInterface
    public void exit() {
        runOnUiThread(this::finish);
    }

    @Override
    protected void onPause() {
        if (web != null) {
            web.evaluateJavascript("window.cuentamePause && window.cuentamePause()", null);
            web.onPause();
        }
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (web != null) {
            web.onResume();
            web.evaluateJavascript("window.cuentameResume && window.cuentameResume()", null);
        }
    }

    @Override
    protected void onDestroy() {
        if (web != null) web.destroy();
        super.onDestroy();
    }
}
