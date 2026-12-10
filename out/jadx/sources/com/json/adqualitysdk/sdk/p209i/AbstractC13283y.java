package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.y */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13283y<T> extends AbstractC13279u<WebView, T> {

    /* JADX INFO: renamed from: ﻛ */
    private AbstractViewOnLayoutChangeListenerC12999ac f99207;

    /* JADX INFO: renamed from: ﾒ */
    private InterfaceC13228ip f99209;

    /* JADX INFO: renamed from: ｋ */
    private Map<T, AbstractViewOnLayoutChangeListenerC12999ac> f99208 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13283y<T>.a f99206 = new a();

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.y$a */
    /* JADX INFO: loaded from: classes.dex */
    public class a {

        /* JADX INFO: renamed from: ﭖ */
        private boolean f99222;

        /* JADX INFO: renamed from: ﮐ */
        private boolean f99223;

        /* JADX INFO: renamed from: ﱟ */
        private boolean f99224;

        /* JADX INFO: renamed from: ﱡ */
        private boolean f99225;

        /* JADX INFO: renamed from: ﺙ */
        private boolean f99226;

        /* JADX INFO: renamed from: ﻏ */
        private boolean f99227;

        /* JADX INFO: renamed from: ﻐ */
        private List<String> f99228;

        /* JADX INFO: renamed from: ﻛ */
        private boolean f99229;

        /* JADX INFO: renamed from: ｋ */
        private String f99230;

        /* JADX INFO: renamed from: ﾇ */
        protected List<String> f99231 = new ArrayList();

        /* JADX INFO: renamed from: ﾒ */
        private boolean f99232;

        /* JADX INFO: renamed from: ﮐ */
        public final AbstractC13283y<T>.a m93470(boolean z2) {
            this.f99224 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ﱟ */
        public final AbstractC13283y<T>.a m93471(boolean z2) {
            this.f99222 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ﺙ */
        public final AbstractC13283y<T>.a m93472(boolean z2) {
            this.f99227 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ﻐ */
        public final AbstractC13283y<T>.a m93473(boolean z2) {
            this.f99223 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        public final AbstractC13283y<T>.a m93474(List<String> list) {
            this.f99228 = list;
            return this;
        }

        /* JADX INFO: renamed from: ﻛ */
        public final AbstractC13283y<T>.a m93475(boolean z2) {
            this.f99229 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ｋ */
        public final AbstractC13283y<T>.a m93476(boolean z2) {
            this.f99232 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        public final AbstractC13283y<T>.a m93477(List<String> list) {
            if (list != null) {
                this.f99231 = list;
            }
            return this;
        }

        /* JADX INFO: renamed from: ﾇ */
        public final AbstractC13283y<T>.a m93478(boolean z2) {
            this.f99226 = z2;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final AbstractC13283y<T>.a m93479(String str) {
            this.f99230 = str;
            return this;
        }

        /* JADX INFO: renamed from: ﾒ */
        public final AbstractC13283y<T>.a m93480(boolean z2) {
            this.f99225 = z2;
            return this;
        }
    }

    public AbstractC13283y(InterfaceC13228ip interfaceC13228ip) {
        this.f99209 = interfaceC13228ip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ﻐ */
    public void m93454(T t2, List<WebView> list) {
        (((a) this.f99206).f99224 ? this.f99208.get(t2) : this.f99207).m90784(list);
        if (((a) this.f99206).f99232) {
            (((a) this.f99206).f99224 ? this.f99208.get(t2) : this.f99207).m90786(Integer.toHexString(list.get(0).hashCode()));
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    void mo93434(T t2) {
        mo92068(new JSONObject(), (((a) this.f99206).f99224 ? this.f99208.get(t2) : this.f99207).m90780(), t2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13279u, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
    /* JADX INFO: renamed from: ﻐ */
    public final /* synthetic */ void mo90781(JSONObject jSONObject, Object obj, Object obj2) {
        super.mo90789(jSONObject, (WebView) obj, obj2);
    }

    /* JADX INFO: renamed from: ﻛ */
    abstract InterfaceC13275q<WebView, T> mo90752();

    /* JADX INFO: renamed from: ﻛ */
    abstract void mo90754(T t2, List<WebView> list);

    /* JADX INFO: renamed from: ﻛ */
    final void m93456(final JSONObject jSONObject, final T t2, String str) {
        boolean z2 = ((a) this.f99206).f99229 && !TextUtils.isEmpty(((a) this.f99206).f99230);
        AbstractViewOnLayoutChangeListenerC12999ac abstractViewOnLayoutChangeListenerC12999acMo90756 = ((a) this.f99206).f99224 ? this.f99208.get(t2) : this.f99207;
        if (abstractViewOnLayoutChangeListenerC12999acMo90756 == null) {
            abstractViewOnLayoutChangeListenerC12999acMo90756 = mo90756();
            if (((a) this.f99206).f99224) {
                this.f99208.put(t2, abstractViewOnLayoutChangeListenerC12999acMo90756);
            } else {
                this.f99207 = abstractViewOnLayoutChangeListenerC12999acMo90756;
            }
            abstractViewOnLayoutChangeListenerC12999acMo90756.m93396(mo90752());
        }
        abstractViewOnLayoutChangeListenerC12999acMo90756.m90782();
        abstractViewOnLayoutChangeListenerC12999acMo90756.m90783(((a) this.f99206).f99230, ((a) this.f99206).f99228, z2, ((a) this.f99206).f99225, ((a) this.f99206).f99227);
        abstractViewOnLayoutChangeListenerC12999acMo90756.m90786(str);
        if (!((a) this.f99206).f99223) {
            super.mo90781(jSONObject, (Object) null, t2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        mo90754(t2, arrayList);
        List<WebView> arrayList2 = new ArrayList<>();
        InterfaceC13228ip interfaceC13228ip = this.f99209;
        if (interfaceC13228ip != null) {
            arrayList2 = interfaceC13228ip.mo92103(t2);
        }
        final List<WebView> listM93126 = C13255jp.m93126(arrayList, arrayList2);
        if (listM93126.isEmpty() || ((a) this.f99206).f99226) {
            View viewMo90757 = mo90757(t2);
            if (viewMo90757 != null) {
                viewMo90757.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.y.3

                    /* JADX INFO: renamed from: ﱟ */
                    private static char f99214 = 788;

                    /* JADX INFO: renamed from: ﺙ */
                    private static int f99215 = 1;

                    /* JADX INFO: renamed from: ﻏ */
                    private static int f99216 = 0;

                    /* JADX INFO: renamed from: ﻐ */
                    private static char f99217 = 63082;

                    /* JADX INFO: renamed from: ﻛ */
                    private static char f99218 = 771;

                    /* JADX INFO: renamed from: ﾒ */
                    private static char f99219 = 19028;

                    /* JADX INFO: renamed from: ﾒ */
                    private static String m93459(String str2, int i3) {
                        String str3;
                        Object charArray = str2;
                        if (str2 != null) {
                            charArray = str2.toCharArray();
                        }
                        char[] cArr = (char[]) charArray;
                        synchronized (C13265k.f98996) {
                            try {
                                char[] cArr2 = new char[cArr.length];
                                C13265k.f98995 = 0;
                                char[] cArr3 = new char[2];
                                while (true) {
                                    int i4 = C13265k.f98995;
                                    if (i4 < cArr.length) {
                                        cArr3[0] = cArr[i4];
                                        cArr3[1] = cArr[i4 + 1];
                                        int i5 = 58224;
                                        for (int i6 = 0; i6 < 16; i6++) {
                                            char c3 = cArr3[1];
                                            char c4 = cArr3[0];
                                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f99219)) ^ ((c4 >>> 5) + f99214)));
                                            cArr3[1] = c5;
                                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f99218) ^ ((c5 + i5) ^ ((c5 << 4) + f99217))));
                                            i5 -= 40503;
                                        }
                                        int i7 = C13265k.f98995;
                                        cArr2[i7] = cArr3[0];
                                        cArr2[i7 + 1] = cArr3[1];
                                        C13265k.f98995 = i7 + 2;
                                    } else {
                                        str3 = new String(cArr2, 0, i3);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str3;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                        try {
                            ArrayList arrayList3 = new ArrayList();
                            AbstractC13283y.this.mo90754(t2, arrayList3);
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            f99215 = (f99216 + 79) % 128;
                            View viewMo90758 = AbstractC13283y.this.mo90757(t2);
                            if (viewMo90758 != null && !AbstractC13283y.this.f99206.f99226) {
                                f99215 = (f99216 + 93) % 128;
                                viewMo90758.removeOnLayoutChangeListener(this);
                            }
                            AbstractC13283y.this.m93454(t2, arrayList3);
                            AbstractC13283y.this.mo92075(new JSONObject(), arrayList3.get(0), t2);
                        } catch (Throwable th) {
                            C13262jw.m93190(m93459("珡ţ馠挻ꜚ♹鉦\udfef矠폧农幁纈檿蒪纾䔍㐠킉컡", 19 - Color.blue(0)).intern(), m93459("☂ፌ⏸풪Ԇ〪㍁焮ꅶ魰^偺\udd4d―罋㡴岸\udbd2\u2fef靇퉒㨯徭䬜", View.MeasureSpec.getMode(0) + 23).intern(), th, false);
                        }
                    }
                });
            }
            if (listM93126.isEmpty()) {
                super.mo90781(jSONObject, (Object) null, t2);
                return;
            }
        }
        if (((a) this.f99206).f99222) {
            C13278t.m93380().post(new Runnable() { // from class: com.ironsource.adqualitysdk.sdk.i.y.1
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC13283y.this.m93454(t2, (List<WebView>) listM93126);
                    AbstractC13283y.super.mo90781(jSONObject, (WebView) listM93126.get(0), t2);
                }
            });
        } else {
            m93454(t2, listM93126);
            super.mo90781(jSONObject, listM93126.get(0), t2);
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13279u
    /* JADX INFO: renamed from: ｋ */
    protected final String mo90785(T t2) {
        return (((a) this.f99206).f99224 ? this.f99208.get(t2) : this.f99207).mo90785(t2);
    }

    /* JADX INFO: renamed from: ｋ */
    void mo93438(T t2, String str) {
        m93456(new JSONObject(), (Object) t2, str);
    }

    /* JADX INFO: renamed from: ﾇ */
    abstract AbstractViewOnLayoutChangeListenerC12999ac mo90756();

    /* JADX INFO: renamed from: ﾒ */
    abstract View mo90757(T t2);

    /* JADX INFO: renamed from: ﾒ */
    final void m93457(InterfaceC13228ip interfaceC13228ip) {
        this.f99209 = interfaceC13228ip;
    }

    /* JADX INFO: renamed from: ﾒ */
    final void m93458(AbstractC13283y<T>.a aVar) {
        this.f99206 = aVar;
    }
}
