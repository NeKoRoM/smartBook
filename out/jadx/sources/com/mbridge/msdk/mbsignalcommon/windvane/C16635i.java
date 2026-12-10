package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.mbsignalcommon.base.C16595e;
import com.mbridge.msdk.mbsignalcommon.mraid.C16622c;
import com.mbridge.msdk.mbsignalcommon.p286c.C16596a;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.i */
/* JADX INFO: loaded from: classes14.dex */
public final class C16635i implements Handler.Callback, InterfaceC16629c {

    /* JADX INFO: renamed from: a */
    protected Pattern f124169a;

    /* JADX INFO: renamed from: b */
    protected String f124170b;

    /* JADX INFO: renamed from: d */
    protected Context f124172d;

    /* JADX INFO: renamed from: e */
    protected WindVaneWebView f124173e;

    /* JADX INFO: renamed from: c */
    protected final int f124171c = 1;

    /* JADX INFO: renamed from: f */
    protected Handler f124174f = new Handler(Looper.getMainLooper(), this);

    public C16635i(Context context) {
        this.f124172d = context;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16629c
    /* JADX INFO: renamed from: a */
    public final void mo113547a(WindVaneWebView windVaneWebView) {
        this.f124173e = windVaneWebView;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16629c
    /* JADX INFO: renamed from: a */
    public final boolean mo113548a(String str) {
        if (!C16636j.m113563a(str)) {
            return false;
        }
        this.f124169a = C16636j.m113564b(str);
        this.f124170b = str;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16629c
    /* JADX INFO: renamed from: b */
    public final void mo113549b(String str) {
        C16627a c16627aM113532a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str != null) {
            c16627aM113532a = C16622c.m113532a(this.f124173e, str);
            if (c16627aM113532a != null) {
                c16627aM113532a.f124143b = this.f124173e;
            } else {
                Matcher matcher = this.f124169a.matcher(str);
                if (matcher.matches()) {
                    c16627aM113532a = new C16627a();
                    int iGroupCount = matcher.groupCount();
                    if (iGroupCount >= 5) {
                        c16627aM113532a.f124147f = matcher.group(5);
                    }
                    if (iGroupCount >= 3) {
                        c16627aM113532a.f124145d = matcher.group(1);
                        c16627aM113532a.f124148g = matcher.group(2);
                        String strGroup = matcher.group(3);
                        c16627aM113532a.f124146e = strGroup;
                        HashMap<String, String> map = C16595e.f124042k;
                        if (map != null && map.containsKey(strGroup)) {
                            c16627aM113532a.f124146e = C16595e.f124042k.get(c16627aM113532a.f124146e);
                        }
                        c16627aM113532a.f124143b = this.f124173e;
                    } else {
                        c16627aM113532a = null;
                    }
                } else {
                    c16627aM113532a = null;
                }
            }
        } else {
            c16627aM113532a = null;
        }
        if (c16627aM113532a == null) {
            return;
        }
        WindVaneWebView windVaneWebView = c16627aM113532a.f124143b;
        Object jsObject = windVaneWebView != null ? windVaneWebView.getJsObject(c16627aM113532a.f124145d) : null;
        if (jsObject == null) {
            return;
        }
        try {
            C16596a.d dVarM113466a = C16596a.m113460a(this.f124172d.getClassLoader(), jsObject.getClass().getName()).m113466a(c16627aM113532a.f124146e, Object.class, String.class);
            dVarM113466a.m113468a();
            if (jsObject instanceof AbstractC16634h) {
                c16627aM113532a.f124142a = dVarM113466a;
                c16627aM113532a.f124144c = jsObject;
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = c16627aM113532a;
                this.f124174f.sendMessage(messageObtain);
            }
        } catch (C16596a.b.a e3) {
            e3.printStackTrace();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C16627a c16627a = (C16627a) message.obj;
        if (c16627a == null) {
            return false;
        }
        try {
            if (message.what == 1) {
                Object obj = c16627a.f124144c;
                C16596a.d dVar = c16627a.f124142a;
                if (dVar != null && obj != null) {
                    dVar.m113467a(obj, c16627a, TextUtils.isEmpty(c16627a.f124147f) ? JsonUtils.EMPTY_JSON : c16627a.f124147f);
                }
                return true;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return false;
    }
}
