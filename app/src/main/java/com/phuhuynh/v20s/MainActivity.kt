package com.phuhuynh.v20s

import android.annotation.SuppressLint
import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast

class MainActivity : Activity() {

    private val syntax = "V20S"
    private val shortCode = "109"

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.addJavascriptInterface(Bridge(), "Android")
        web.webViewClient = object : WebViewClient() {
            @Deprecated("Deprecated in Java")
            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                if (url != null && url.startsWith("sms")) openSms()
                return true
            }
        }
        web.loadDataWithBaseURL(null, PAGE, "text/html", "utf-8", null)
        setContentView(web)
    }

    private fun openSms() {
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$shortCode"))
        intent.putExtra("sms_body", syntax)
        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Không mở được app Tin nhắn", Toast.LENGTH_LONG).show()
        }
    }

    inner class Bridge {
        @JavascriptInterface
        fun copy(text: String) {
            val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            cm.setPrimaryClip(ClipData.newPlainText("sms", text))
        }
    }
}

private val PAGE = """
<!DOCTYPE html>
<html lang="vi"><head><meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
:root{--bg:#f3f6f1;--surface:#fff;--ink:#16241b;--muted:#53665a;--accent:#0a7a3d;--accent-ink:#fff;--line:#d5dfd7}
@media (prefers-color-scheme: dark){:root{--bg:#0f1a13;--surface:#17251c;--ink:#e8f1ea;--muted:#a3b6a9;--accent:#3ddc84;--accent-ink:#06210f;--line:#2a3d30;color-scheme:dark}}
*{box-sizing:border-box}
body{margin:0;background:var(--bg);color:var(--ink);font-family:system-ui,sans-serif;line-height:1.5}
main{max-width:480px;margin:0 auto;padding:28px 20px 40px}
h1{font-size:1.5rem;margin:0 0 6px}
.sub{color:var(--muted);margin:0 0 24px;font-size:1.05rem}
.card{background:var(--surface);border:1px solid var(--line);border-radius:16px;padding:20px}
.row{display:flex;justify-content:space-between;align-items:baseline;padding:10px 0;border-bottom:1px solid var(--line);font-size:1.1rem}
.row:last-of-type{border-bottom:0}
.row span{color:var(--muted)}
.row b{font-size:1.5rem;letter-spacing:.04em}
.send{display:block;margin-top:18px;padding:20px 16px;border-radius:14px;background:var(--accent);color:var(--accent-ink);font-size:1.3rem;font-weight:700;text-align:center;text-decoration:none}
.copy{display:block;width:100%;margin-top:12px;padding:14px;border-radius:12px;border:1px solid var(--line);background:transparent;color:var(--ink);font:inherit;font-size:1rem}
#msg{min-height:1.5em;margin:10px 0 0;color:var(--muted);text-align:center;font-size:.95rem}
ol{padding-left:22px;margin:24px 0 0;font-size:1.05rem}
li{margin-bottom:8px}
.note{margin-top:20px;color:var(--muted);font-size:.9rem}
</style></head>
<body><main>
<h1>Đăng ký gói V20S</h1>
<p class="sub">Bấm một nút, tin nhắn đã soạn sẵn.</p>
<section class="card">
<div class="row"><span>Nội dung</span><b>V20S</b></div>
<div class="row"><span>Gửi tới</span><b>109</b></div>
<a class="send" href="sms:109?body=V20S">Soạn V20S gửi 109</a>
<button id="copy" class="copy" type="button">Sao chép nội dung V20S</button>
<p id="msg"></p>
</section>
<ol>
<li>Bấm nút xanh ở trên.</li>
<li>Ứng dụng Tin nhắn mở ra, đã có sẵn số 109 và nội dung V20S.</li>
<li>Bấm Gửi, rồi chờ tin nhắn xác nhận từ nhà mạng.</li>
</ol>
<p class="note">Nên kiểm tra cước và điều kiện gói với nhà mạng trước khi đăng ký.</p>
</main>
<script>
document.getElementById('copy').addEventListener('click',function(){
  var m=document.getElementById('msg');
  try{Android.copy('V20S');m.textContent='Đã sao chép V20S.'}
  catch(e){m.textContent='Không sao chép được. Hãy tự gõ V20S.'}
});
</script>
</body></html>
""".trimIndent()
