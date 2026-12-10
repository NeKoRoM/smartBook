package com.json.adqualitysdk.sdk.p209i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.ISAdQualityAdType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.http2.Settings;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci */
/* JADX INFO: loaded from: classes6.dex */
public class C13059ci {

    /* JADX INFO: renamed from: ﭖ */
    private static int f97458 = 0;

    /* JADX INFO: renamed from: ﮉ */
    private static int f97461 = 1;

    /* JADX INFO: renamed from: ﮐ */
    private AbstractC13249jj f97463 = null;

    /* JADX INFO: renamed from: ﱟ */
    private JSONObject f97464;

    /* JADX INFO: renamed from: ﱡ */
    private C13280v f97465;

    /* JADX INFO: renamed from: ﺙ */
    private C13248ji f97466;

    /* JADX INFO: renamed from: ﻏ */
    private C13062cl f97467;

    /* JADX INFO: renamed from: ﻐ */
    private C13075cy f97468;

    /* JADX INFO: renamed from: ﻛ */
    private AbstractC13025bb f97469;

    /* JADX INFO: renamed from: ｋ */
    private InterfaceC13058ch f97470;

    /* JADX INFO: renamed from: ﾇ */
    private C13198hm f97471;

    /* JADX INFO: renamed from: ﾒ */
    private C13094dq f97472;

    /* JADX INFO: renamed from: ﭸ */
    private static char[] f97460 = {'4', 'k', 'k', 'K', 'P', 'k', 'i', 'i', 'l', 's', 'n', 'Z', 'X', 'R', 'S', 'l', 'q', 'n', 'i', '[', '[', 'o', 'q', 'j', 'f', 'e', 'n', 23, '9', 136, 159, 157, 157, 'v', 'n', 151, 152, 144, 151, 155, 152, 151, 'p', 'o', 154, 154, 150, 158, 'w', 'r', 155, 158, 155, 129, 'Z', ';', 'p', 'k', 'i', 'i', 's', 'g', 207, 199, 196, 181, 182, 203, 195, 16, 'B', 'i', 'k', 'n', 'l', 'Y', '6', 'I', 'p', 'j', 'C', 'G', 'n', 'l', 'n', 'n', 'k', 'k', 'g', 'e', 'd', 'd', 195, 197, 202, 203, 197, 190, 175, 173, 197, 197, 189, 196, 199, 197, 199, 186, 191, 'U', 175, 173, 157, 169, 188, 180, 181, 181, 180, 177, 152, 152, 168, 'j', 202, 211, 230, 221, 217, 202, 208, 225, 218, 210, 208, 213, 214, 220, '5', 'n', 'a', 'a', 'k', 'e', 'g', 'p', '9', 'v', 'k', 'i', 'd', 'c', 't', 'o', 'l', 's', '8', 'r', 't', 'l', 'l', 'I', 'I', 'k', 'i', 'i', 'l', 's', 'n', 'j', 'F', 'C', 'j', 'k', 'n', 's', 'p', 'h', 'a', '@', '&', '&', 'B', 'i', 'q', 'r', 'j', 'C', 'J', 'q', 'n', 'G', 'E', 164, 195, 194, 198, 207, '5', 'f', 'h', 'G', 'G', 'n', 'q', 'n', 'E', 'J', 'k', 'b', '@', 'C', 'j', 'k', 'n', 'j', 'c', 'k', 'j', 'A', 'I', 'p', 'p', 'r', '[', '\\', 'k', 'd', 'i', 186, 177, 198, 204, 206, 207, 193, 160, 177, 211, 202, 194, 195, 194, 200, '6', 'j', 'k', 'j', 'C', 'B', 'm', 'm', 'i', 'q', 'J', '2', '[', 'r', 'p', 'p', 'I', 'D', 'd', 'g', 'i', C13832nb.f102278T, 128, 131, 128, 'x', Ascii.MAX, 129, 'v', 't', 't', 's', 's'};

    /* JADX INFO: renamed from: ﭴ */
    private static char f97459 = 6;

    /* JADX INFO: renamed from: ﮌ */
    private static char[] f97462 = {'R', 'e', 'm', 'o', 't', 'A', 'd', 'L', 'i', 's', 'n', 'r', 'a', 'c', 'v', 'y', 'w', 'f', 'l', ' ', 'u', 'C', 'N', 'j', 'J', 'E', 'x', 'S', '_', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$a$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes5.dex */
        final class AnonymousClass2 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻐ */
            private /* synthetic */ JSONObject f97549;

            /* JADX INFO: renamed from: ﻛ */
            private /* synthetic */ Object f97550;

            /* JADX INFO: renamed from: ｋ */
            private /* synthetic */ Object f97551;

            /* JADX INFO: renamed from: ﾇ */
            private /* synthetic */ Object f97552;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ InterfaceC13275q f97553;

            AnonymousClass2(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f97553 = interfaceC13275q;
                this.f97549 = jSONObject;
                this.f97552 = obj;
                this.f97550 = obj2;
                this.f97551 = obj3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97553.mo92072(this.f97549, this.f97552, this.f97550, this.f97551);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$b */
    /* JADX INFO: loaded from: classes.dex */
    class b<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$b$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes11.dex */
        final class AnonymousClass1 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻐ */
            private /* synthetic */ Object f97554;

            /* JADX INFO: renamed from: ﻛ */
            private /* synthetic */ Object f97555;

            /* JADX INFO: renamed from: ｋ */
            private /* synthetic */ JSONObject f97556;

            /* JADX INFO: renamed from: ﾇ */
            private /* synthetic */ InterfaceC13275q f97557;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ Object f97558;

            AnonymousClass1(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f97557 = interfaceC13275q;
                this.f97556 = jSONObject;
                this.f97555 = obj;
                this.f97558 = obj2;
                this.f97554 = obj3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97557.mo92077(this.f97556, this.f97555, this.f97558, this.f97554);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$c */
    /* JADX INFO: loaded from: classes4.dex */
    class c<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$c$4, reason: invalid class name */
        /* JADX INFO: loaded from: classes.dex */
        final class AnonymousClass4 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻛ */
            private /* synthetic */ JSONObject f97559;

            /* JADX INFO: renamed from: ｋ */
            private /* synthetic */ Object f97560;

            /* JADX INFO: renamed from: ﾇ */
            private /* synthetic */ Object f97561;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ InterfaceC13275q f97562;

            AnonymousClass4(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2) {
                this.f97562 = interfaceC13275q;
                this.f97559 = jSONObject;
                this.f97561 = obj;
                this.f97560 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97562.mo92068(this.f97559, this.f97561, this.f97560);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$d */
    class d<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$d$3, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        final class AnonymousClass3 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻐ */
            private /* synthetic */ Object f97563;

            /* JADX INFO: renamed from: ﻛ */
            private /* synthetic */ InterfaceC13275q f97564;

            /* JADX INFO: renamed from: ﾇ */
            private /* synthetic */ JSONObject f97565;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ Object f97566;

            AnonymousClass3(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2) {
                this.f97564 = interfaceC13275q;
                this.f97565 = jSONObject;
                this.f97566 = obj;
                this.f97563 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97564.mo90789(this.f97565, this.f97566, this.f97563);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$e */
    class e<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$e$3, reason: invalid class name */
        /* JADX INFO: loaded from: classes7.dex */
        final class AnonymousClass3 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻛ */
            private /* synthetic */ Object f97567;

            /* JADX INFO: renamed from: ｋ */
            private /* synthetic */ Object f97568;

            /* JADX INFO: renamed from: ﾇ */
            private /* synthetic */ InterfaceC13275q f97569;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ JSONObject f97570;

            AnonymousClass3(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2) {
                this.f97569 = interfaceC13275q;
                this.f97570 = jSONObject;
                this.f97568 = obj;
                this.f97567 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97569.mo90781(this.f97570, this.f97568, this.f97567);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$f */
    class f<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$f$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        final class AnonymousClass1 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻐ */
            private /* synthetic */ JSONObject f97571;

            /* JADX INFO: renamed from: ｋ */
            private /* synthetic */ Object f97572;

            /* JADX INFO: renamed from: ﾇ */
            private /* synthetic */ InterfaceC13275q f97573;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ Object f97574;

            AnonymousClass1(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2) {
                this.f97573 = interfaceC13275q;
                this.f97571 = jSONObject;
                this.f97574 = obj;
                this.f97572 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97573.mo92075(this.f97571, this.f97574, this.f97572);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$h */
    class h<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$h$3, reason: invalid class name */
        /* JADX INFO: loaded from: classes5.dex */
        final class AnonymousClass3 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻐ */
            private /* synthetic */ Object f97575;

            /* JADX INFO: renamed from: ﻛ */
            private /* synthetic */ Object f97576;

            /* JADX INFO: renamed from: ｋ */
            private /* synthetic */ JSONObject f97577;

            /* JADX INFO: renamed from: ﾇ */
            private /* synthetic */ InterfaceC13275q f97578;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ Object f97579;

            AnonymousClass3(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                this.f97578 = interfaceC13275q;
                this.f97577 = jSONObject;
                this.f97576 = obj;
                this.f97575 = obj2;
                this.f97579 = obj3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97578.mo92069(this.f97577, this.f97576, this.f97575, this.f97579);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$j */
    /* JADX INFO: loaded from: classes11.dex */
    class j<K, T> {

        /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ci$j$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes6.dex */
        final class AnonymousClass1 extends AbstractRunnableC13227io {

            /* JADX INFO: renamed from: ﻐ */
            private /* synthetic */ InterfaceC13275q f97580;

            /* JADX INFO: renamed from: ﻛ */
            private /* synthetic */ JSONObject f97581;

            /* JADX INFO: renamed from: ｋ */
            private /* synthetic */ Object f97582;

            /* JADX INFO: renamed from: ﾒ */
            private /* synthetic */ Object f97583;

            AnonymousClass1(InterfaceC13275q interfaceC13275q, JSONObject jSONObject, Object obj, Object obj2) {
                this.f97580 = interfaceC13275q;
                this.f97581 = jSONObject;
                this.f97582 = obj;
                this.f97583 = obj2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                this.f97580.mo92071(this.f97581, this.f97582, this.f97583);
            }
        }
    }

    protected C13059ci(C13062cl c13062cl, C13075cy c13075cy, AbstractC13025bb abstractC13025bb, C13198hm c13198hm, C13094dq c13094dq) {
        this.f97471 = c13198hm;
        C13094dq c13094dq2 = new C13094dq(new HashMap(), c13094dq, true);
        this.f97472 = c13094dq2;
        c13094dq2.m92505(m92060().m92705());
        c13094dq.m92509(c13198hm.m92708(), this);
        this.f97468 = c13075cy;
        this.f97469 = abstractC13025bb;
        this.f97470 = m92004();
        this.f97467 = c13062cl;
        this.f97465 = new C13280v();
        m92031(m92042("\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001", true, new int[]{0, 27, 0, 20}).intern(), new ArrayList());
        m92008();
    }

    /* JADX INFO: renamed from: 爫 */
    private InterfaceC13058ch m92004() {
        InterfaceC13058ch interfaceC13058ch = new InterfaceC13058ch() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.3
            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13058ch
            /* JADX INFO: renamed from: ﾇ */
            public final void mo92003(final String str, final List<Object> list) {
                final boolean z2 = true;
                final boolean z3 = false;
                C13059ci.m92044(C13059ci.this, str, true, false, list);
                C13059ci.m92036(C13059ci.this, new AbstractC13219ig() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.3.3
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        C13059ci.m92044(C13059ci.this, str, false, z3, list);
                    }
                }, false);
                C13059ci.m92036(C13059ci.this, new AbstractC13219ig() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.3.3
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        C13059ci.m92044(C13059ci.this, str, false, z2, list);
                    }
                }, true);
            }
        };
        f97458 = (f97461 + 39) % 128;
        return interfaceC13058ch;
    }

    /* JADX INFO: renamed from: ﬤ */
    private void m92005() {
        f97461 = (f97458 + 55) % 128;
        this.f97465.m93403();
        f97461 = (f97458 + 91) % 128;
    }

    /* JADX INFO: renamed from: סּ */
    private AbstractC13249jj m92006() {
        AbstractC13249jj abstractC13249jj = new AbstractC13249jj() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.5
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                C13059ci c13059ci = C13059ci.this;
                c13059ci.m92059(C13223ik.f98599, C13059ci.m92043(c13059ci, activity, (Bundle) null));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                C13059ci c13059ci = C13059ci.this;
                c13059ci.m92059(C13223ik.f98601, C13059ci.m92043(c13059ci, activity, (Bundle) null));
            }
        };
        int i3 = f97458 + 87;
        f97461 = i3 % 128;
        if (i3 % 2 != 0) {
            return abstractC13249jj;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ */
    private C13091dn m92007() {
        f97458 = (f97461 + 49) % 128;
        C13091dn c13091dnM92133 = m92054().m92133();
        f97458 = (f97461 + 63) % 128;
        return c13091dnM92133;
    }

    /* JADX INFO: renamed from: ﭸ */
    private void m92008() {
        f97458 = (f97461 + 19) % 128;
        Iterator<C13084dg> it = m92060().m92703().iterator();
        while (it.hasNext()) {
            int i3 = f97458 + 47;
            f97461 = i3 % 128;
            if (i3 % 2 == 0) {
                m92038(it.next());
                throw null;
            }
            C13084dg next = it.next();
            if (m92038(next)) {
                m92045(next);
            }
        }
    }

    /* JADX INFO: renamed from: ﮉ */
    private void m92009() {
        f97458 = (f97461 + 1) % 128;
        this.f97465.m93406();
        f97458 = (f97461 + 9) % 128;
    }

    /* JADX INFO: renamed from: ﮌ */
    private void m92010() {
        f97458 = (f97461 + 25) % 128;
        this.f97465.m93409();
        f97458 = (f97461 + 53) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    private C13272n m92011(final boolean z2) {
        C13272n c13272n = new C13272n() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.12

            /* JADX INFO: renamed from: ﻐ */
            private static int f97482 = 1;

            /* JADX INFO: renamed from: ﾇ */
            private static char[] f97483 = {135, 271, 282, 280, 273, 281, 284, 281, 257, 255, 269, '0', 'b', 'T', 'V', 'n', 'q', 'n', 'f', 'm', 'o', 'd', 'T', '^', 'v', 's', 'i', 245, 278, 275, 278, 279, 285, 277, 283, 286, '0', 'b', 'S', 'W', 'j', 'f', 'g', 'h', 'd', 'U', '\\', 'p', 'n', '[', '^', '3', 'g', 'X', '\\', 'r', 'v', 'q', 'i', ':', 'j', 'b', 'e', 'f', 'd', 'm', 'o', 'g', 'n', '\\', 'Z', 'K', 142, 131, 'r', 'u', 141, 144, 142, 137, 't', 'w', 138, 135, 137, 145, '|', '}', 141, 137, 145, '7', 'n', 'Y', ']', 'm', 'i', 'q', 'k', 'l', 't', 's', '<', 'v', 'n', 'o', 'o', 'n', 'k', 'R', '7', 'P', 'k', 'i', 'i', 'l', 's', 'n', 'Z', 'X', 'R'};

            /* JADX INFO: renamed from: ﾒ */
            private static int f97484;

            /* JADX INFO: renamed from: ｋ */
            private void m92078(String str, JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                C13059ci c13059ci = C13059ci.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m92079("\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001", true, new int[]{102, 19, 0, 8}).intern());
                sb.append(str);
                C13059ci.m92044(c13059ci, sb.toString(), z2, false, Arrays.asList(jSONObject, webView, obj, activity));
                f97484 = (f97482 + 79) % 128;
            }

            /* JADX INFO: renamed from: ﾒ */
            private static String m92079(String str, boolean z3, int[] iArr) throws UnsupportedEncodingException {
                String str2;
                Object bytes = str;
                if (str != null) {
                    bytes = str.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                synchronized (C13158g.f98230) {
                    try {
                        int i3 = iArr[0];
                        int i4 = iArr[1];
                        int i5 = iArr[2];
                        int i6 = iArr[3];
                        char[] cArr = new char[i4];
                        System.arraycopy(f97483, i3, cArr, 0, i4);
                        if (bArr != null) {
                            char[] cArr2 = new char[i4];
                            C13158g.f98229 = 0;
                            char c3 = 0;
                            while (true) {
                                int i7 = C13158g.f98229;
                                if (i7 >= i4) {
                                    break;
                                }
                                if (bArr[i7] == 1) {
                                    cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                                } else {
                                    cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                                }
                                c3 = cArr2[i7];
                                C13158g.f98229 = i7 + 1;
                            }
                            cArr = cArr2;
                        }
                        if (i6 > 0) {
                            char[] cArr3 = new char[i4];
                            System.arraycopy(cArr, 0, cArr3, 0, i4);
                            int i8 = i4 - i6;
                            System.arraycopy(cArr3, 0, cArr, i8, i6);
                            System.arraycopy(cArr3, i6, cArr, 0, i8);
                        }
                        if (z3) {
                            char[] cArr4 = new char[i4];
                            C13158g.f98229 = 0;
                            while (true) {
                                int i9 = C13158g.f98229;
                                if (i9 >= i4) {
                                    break;
                                }
                                cArr4[i9] = cArr[(i4 - i9) - 1];
                                C13158g.f98229 = i9 + 1;
                            }
                            cArr = cArr4;
                        }
                        if (i5 > 0) {
                            C13158g.f98229 = 0;
                            while (true) {
                                int i10 = C13158g.f98229;
                                if (i10 >= i4) {
                                    break;
                                }
                                cArr[i10] = (char) (cArr[i10] - iArr[2]);
                                C13158g.f98229 = i10 + 1;
                            }
                        }
                        str2 = new String(cArr);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﻐ */
            public final void mo90789(JSONObject jSONObject, WebView webView, Activity activity) {
                f97482 = (f97484 + 3) % 128;
                m92078(m92079("\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001", false, new int[]{11, 16, 0, 0}).intern(), jSONObject, webView, null, activity);
                f97482 = (f97484 + 101) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo90781(JSONObject jSONObject, WebView webView, Activity activity) {
                f97484 = (f97482 + 77) % 128;
                mo90781(jSONObject, webView, activity);
                f97482 = (f97484 + 35) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92071(JSONObject jSONObject, WebView webView, Activity activity) {
                f97484 = (f97482 + 25) % 128;
                m92078(m92079("\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001", false, new int[]{91, 11, 0, 7}).intern(), jSONObject, webView, null, activity);
                f97482 = (f97484 + 119) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92072(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                int i3 = f97484 + 69;
                f97482 = i3 % 128;
                m92078((i3 % 2 == 0 ? m92079("\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001", true, new int[]{36, 15, 0, 0}) : m92079("\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001", false, new int[]{36, 15, 0, 0})).intern(), jSONObject, webView, obj, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92068(JSONObject jSONObject, WebView webView, Activity activity) {
                f97484 = (f97482 + 21) % 128;
                mo92068(jSONObject, webView, activity);
                int i3 = f97482 + 49;
                f97484 = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 71 / 0;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92069(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f97484 = (f97482 + 113) % 128;
                mo92069(jSONObject, webView, obj, activity);
                f97482 = (f97484 + 57) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ｋ */
            public final void mo92068(JSONObject jSONObject, WebView webView, Activity activity) {
                int i3 = f97482 + 15;
                f97484 = i3 % 128;
                m92078((i3 % 2 != 0 ? m92079("\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001", true, new int[]{51, 8, 5, 0}) : m92079("\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001", false, new int[]{51, 8, 5, 0})).intern(), jSONObject, webView, null, activity);
                f97482 = (f97484 + 65) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92071(JSONObject jSONObject, WebView webView, Activity activity) {
                int i3 = f97484 + 55;
                f97482 = i3 % 128;
                int i4 = i3 % 2;
                mo92071(jSONObject, webView, activity);
                if (i4 == 0) {
                    throw null;
                }
                int i5 = f97482 + 23;
                f97484 = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 85 / 0;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92072(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f97484 = (f97482 + 49) % 128;
                mo92072(jSONObject, webView, obj, activity);
                int i3 = f97484 + 33;
                f97482 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90781(JSONObject jSONObject, WebView webView, Activity activity) {
                int i3 = f97484 + 33;
                f97482 = i3 % 128;
                m92078((i3 % 2 == 0 ? m92079("\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", true, new int[]{0, 11, 171, 0}) : m92079("\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", true, new int[]{0, 11, 171, 0})).intern(), jSONObject, webView, null, activity);
                f97482 = (f97484 + 33) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾇ */
            public final void mo92077(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                int i3 = f97484 + 67;
                f97482 = i3 % 128;
                m92078((i3 % 2 == 0 ? m92079((String) null, true, new int[]{27, 9, 178, 3}) : m92079((String) null, true, new int[]{27, 9, 178, 3})).intern(), jSONObject, webView, obj, activity);
                int i4 = f97482 + 123;
                f97484 = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo92075(JSONObject jSONObject, WebView webView, Activity activity) {
                f97482 = (f97484 + 61) % 128;
                mo92075(jSONObject, webView, activity);
                f97484 = (f97482 + 51) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92075(JSONObject jSONObject, WebView webView, Activity activity) {
                int i3 = f97482 + 91;
                f97484 = i3 % 128;
                m92078((i3 % 2 != 0 ? m92079("\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001", true, new int[]{59, 12, 0, 6}) : m92079("\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001", false, new int[]{59, 12, 0, 6})).intern(), jSONObject, webView, null, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92069(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f97484 = (f97482 + 37) % 128;
                m92078(m92079("\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000", false, new int[]{71, 20, 32, 0}).intern(), jSONObject, webView, obj, activity);
                f97484 = (f97482 + 23) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo90789(JSONObject jSONObject, WebView webView, Activity activity) {
                int i3 = f97484 + BuildConfig.API_LEVEL;
                f97482 = i3 % 128;
                int i4 = i3 % 2;
                mo90789(jSONObject, webView, activity);
                if (i4 == 0) {
                    throw null;
                }
                int i5 = f97482 + 7;
                f97484 = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo92077(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                int i3 = f97482 + 73;
                f97484 = i3 % 128;
                int i4 = i3 % 2;
                mo92077(jSONObject, webView, obj, activity);
                if (i4 != 0) {
                    throw null;
                }
                f97484 = (f97482 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
            }
        };
        int i3 = f97458 + 25;
        f97461 = i3 % 128;
        if (i3 % 2 != 0) {
            return c13272n;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92012(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f97462;
                char c3 = f97459;
                char[] cArr3 = new char[i3];
                if (i3 % 2 != 0) {
                    i3--;
                    cArr3[i3] = (char) (cArr[i3] - b3);
                }
                if (i3 > 1) {
                    C13185h.f98356 = 0;
                    while (true) {
                        int i4 = C13185h.f98356;
                        if (i4 >= i3) {
                            break;
                        }
                        C13185h.f98355 = cArr[i4];
                        C13185h.f98358 = cArr[C13185h.f98356 + 1];
                        if (C13185h.f98355 == C13185h.f98358) {
                            cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                            cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                        } else {
                            C13185h.f98359 = C13185h.f98355 / c3;
                            C13185h.f98354 = C13185h.f98355 % c3;
                            C13185h.f98357 = C13185h.f98358 / c3;
                            C13185h.f98352 = C13185h.f98358 % c3;
                            if (C13185h.f98354 == C13185h.f98352) {
                                C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i7 = C13185h.f98356;
                                cArr3[i7] = cArr2[i5];
                                cArr3[i7 + 1] = cArr2[i6];
                            } else if (C13185h.f98359 == C13185h.f98357) {
                                C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i10 = C13185h.f98356;
                                cArr3[i10] = cArr2[i8];
                                cArr3[i10 + 1] = cArr2[i9];
                            } else {
                                int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                int i13 = C13185h.f98356;
                                cArr3[i13] = cArr2[i11];
                                cArr3[i13 + 1] = cArr2[i12];
                            }
                        }
                        C13185h.f98356 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private List<String> m92013(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (m92020(str)) {
                f97458 = (f97461 + 21) % 128;
                String strM92034 = m92034(str);
                if (strM92034 != null) {
                    arrayList.add(strM92034);
                }
                f97461 = (f97458 + 81) % 128;
            } else {
                arrayList.add(str);
            }
        }
        int i3 = f97458 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
        f97461 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 60 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻐ */
    private JSONObject m92014(Activity activity, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C13223ik.f98634, m92054().m92143());
            jSONObject.put(C13223ik.f98592, m92054().m92139());
            jSONObject.put(C13223ik.f98589, m92054().m92134());
            jSONObject.put(m92012(7 - TextUtils.getOffsetBefore("", 0), (byte) (TextUtils.indexOf("", "", 0, 0) + 20), "\r\u000e\n\u001c\u000e\u0000y").intern(), activity.getClass().getName());
            if (bundle != null) {
                int i3 = f97458 + 87;
                f97461 = i3 % 128;
                if (i3 % 2 == 0) {
                    jSONObject.put(m92012(93 % TextUtils.getCapsMode("", 1, 1), (byte) (84 >>> TextUtils.lastIndexOf("", (char) 30)), "\r\u000e\u0003\u001c\u0000\u0010\u0005\u0002").intern(), false);
                } else {
                    jSONObject.put(m92012(8 - TextUtils.getCapsMode("", 0, 0), (byte) (TextUtils.lastIndexOf("", '0') + 58), "\r\u000e\u0003\u001c\u0000\u0010\u0005\u0002").intern(), true);
                }
            }
            f97461 = (f97458 + 65) % 128;
        } catch (JSONException unused) {
            C13270l.m93301(m92012(16 - KeyEvent.getDeadChar(0, 0), (byte) (98 - View.MeasureSpec.getMode(0)), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\b\t\n\u0003\u0004\u0007\u0005\u0007").intern(), m92042("\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000", true, new int[]{198, 30, 0, 27}).intern());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92015(C13084dg c13084dg) {
        f97461 = (f97458 + 21) % 128;
        JSONObject jSONObjectM92029 = m92029(c13084dg.m92389());
        if (jSONObjectM92029 != null) {
            int i3 = f97461 + 77;
            f97458 = i3 % 128;
            int i4 = i3 % 2;
            m92019(jSONObjectM92029, m92033(false), m92033(true));
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92016(final AbstractC13219ig abstractC13219ig, boolean z2) {
        f97458 = (f97461 + 15) % 128;
        try {
            if (z2) {
                C13278t.m93386(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.7
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        C13278t.m93381(abstractC13219ig);
                    }
                });
                return;
            }
            C13278t.m93381(abstractC13219ig);
            int i3 = f97461 + 9;
            f97458 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92017(String str, C13084dg c13084dg) {
        JSONObject jSONObjectM92029 = m92029(c13084dg.m92389());
        if (jSONObjectM92029 != null) {
            int i3 = f97461 + 123;
            f97458 = i3 % 128;
            if (i3 % 2 != 0) {
                if (!jSONObjectM92029.has(m92042("\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001", false, new int[]{91, 18, 89, 2}).intern())) {
                    return;
                }
            } else if (!jSONObjectM92029.has(m92042("\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001", false, new int[]{91, 18, 89, 2}).intern())) {
                return;
            }
            C13247jh.e eVarM93092 = C13247jh.e.m93092(jSONObjectM92029.optString(m92042("\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001", false, new int[]{91, 18, 89, 2}).intern(), null));
            String strM92041 = m92041(str, jSONObjectM92029);
            if (eVarM93092 != null) {
                f97461 = (f97458 + 47) % 128;
                C13247jh.m93087().m93090(strM92041, eVarM93092);
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92018(JSONObject jSONObject, C13277s c13277s, C13277s c13277s2) {
        int i3 = f97458 + 93;
        f97461 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f97465.m93408(jSONObject, m92027(c13277s, c13277s2));
        } else {
            this.f97465.m93408(jSONObject, m92027(c13277s, c13277s2));
            int i4 = 78 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private void m92019(JSONObject jSONObject, C13281w c13281w, C13281w c13281w2) {
        int i3 = f97461 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f97458 = i3 % 128;
        if (i3 % 2 != 0) {
            this.f97465.m93405(jSONObject, m92040(c13281w, c13281w2));
            throw null;
        }
        this.f97465.m93405(jSONObject, m92040(c13281w, c13281w2));
        int i4 = f97461 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f97458 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static boolean m92020(String str) {
        f97461 = (f97458 + 117) % 128;
        boolean zEndsWith = str.endsWith(m92042("\u0000\u0001\u0001\u0001\u0000\u0000", false, new int[]{PsExtractor.AUDIO_STREAM, 6, 92, 0}).intern());
        f97458 = (f97461 + 113) % 128;
        return zEndsWith;
    }

    /* JADX INFO: renamed from: ﻐ */
    private boolean m92021(JSONObject jSONObject, String str) {
        f97458 = (f97461 + 101) % 128;
        Object objOpt = jSONObject.opt(str);
        try {
            if (objOpt instanceof String) {
                String str2 = (String) objOpt;
                if (m92020(str2)) {
                    f97461 = (f97458 + 7) % 128;
                    String strM92034 = m92034(str2);
                    if (strM92034 == null) {
                        String strM92050 = m92050();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m92012(View.getDefaultSize(0, 0) + 6, (byte) (73 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), "\u0016\u0013\u000f\u0006\u0007\u0015").intern());
                        sb.append(str2);
                        sb.append(m92042("\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000", true, new int[]{156, 36, 0, 0}).intern());
                        C13066cp.m92183(strM92050, sb.toString());
                        f97461 = (f97458 + 85) % 128;
                        return false;
                    }
                    jSONObject.put(str, strM92034);
                    f97458 = (f97461 + 69) % 128;
                }
            } else if (objOpt instanceof JSONArray) {
                jSONObject.put(str, new JSONArray((Collection) m92013(C13263jx.m93208((JSONArray) objOpt))));
            }
        } catch (JSONException unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: ﻛ */
    private C13272n m92022(final C13272n c13272n, final C13272n c13272n2) {
        int i3 = f97458 + 29;
        f97461 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (c13272n == null) {
            c13272n = new C13272n();
            f97458 = (f97461 + 29) % 128;
        }
        if (c13272n2 == null) {
            c13272n2 = new C13272n();
        }
        C13272n c13272n3 = new C13272n() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.15
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﻐ */
            public final void mo90789(JSONObject jSONObject, WebView webView, Activity activity) {
                c13272n2.mo90789(jSONObject, webView, activity);
                C13278t.m93387(new d.AnonymousClass3(c13272n, jSONObject, webView, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo90781(JSONObject jSONObject, WebView webView, Activity activity) {
                mo90781(jSONObject, webView, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92071(JSONObject jSONObject, WebView webView, Activity activity) {
                c13272n2.mo92071(jSONObject, webView, activity);
                C13278t.m93387(new j.AnonymousClass1(c13272n, jSONObject, webView, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92072(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                c13272n2.mo92072(jSONObject, webView, obj, activity);
                C13278t.m93387(new a.AnonymousClass2(c13272n, jSONObject, webView, obj, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92068(JSONObject jSONObject, WebView webView, Activity activity) {
                mo92068(jSONObject, webView, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92069(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                mo92069(jSONObject, webView, obj, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ｋ */
            public final void mo92068(JSONObject jSONObject, WebView webView, Activity activity) {
                c13272n2.mo92068(jSONObject, webView, activity);
                C13278t.m93387(new c.AnonymousClass4(c13272n, jSONObject, webView, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92071(JSONObject jSONObject, WebView webView, Activity activity) {
                mo92071(jSONObject, webView, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92072(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                mo92072(jSONObject, webView, obj, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90781(JSONObject jSONObject, WebView webView, Activity activity) {
                c13272n2.mo90781(jSONObject, webView, activity);
                C13278t.m93387(new e.AnonymousClass3(c13272n, jSONObject, webView, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾇ */
            public final void mo92077(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                c13272n2.mo92077(jSONObject, webView, obj, activity);
                C13278t.m93387(new b.AnonymousClass1(c13272n, jSONObject, webView, obj, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo92075(JSONObject jSONObject, WebView webView, Activity activity) {
                mo92075(jSONObject, webView, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92075(JSONObject jSONObject, WebView webView, Activity activity) {
                c13272n2.mo92075(jSONObject, webView, activity);
                C13278t.m93387(new f.AnonymousClass1(c13272n, jSONObject, webView, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13272n
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92069(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                c13272n2.mo92069(jSONObject, webView, obj, activity);
                C13278t.m93387(new h.AnonymousClass3(c13272n, jSONObject, webView, obj, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo90789(JSONObject jSONObject, WebView webView, Activity activity) {
                mo90789(jSONObject, webView, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13272n, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo92077(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                mo92077(jSONObject, webView, obj, activity);
            }
        };
        int i4 = f97461 + 61;
        f97458 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
        return c13272n3;
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92023(C13084dg c13084dg) {
        int i3 = f97458 + 27;
        f97461 = i3 % 128;
        if (i3 % 2 == 0) {
            m92029(c13084dg.m92389());
            throw null;
        }
        JSONObject jSONObjectM92029 = m92029(c13084dg.m92389());
        if (jSONObjectM92029 != null) {
            f97458 = (f97461 + 57) % 128;
            String strM92386 = c13084dg.m92386();
            C13277s c13277sM92028 = m92028(true);
            C13277s c13277sM92029 = m92028(false);
            if (TextUtils.isEmpty(strM92386)) {
                m92018(jSONObjectM92029, c13277sM92029, c13277sM92028);
                f97461 = (f97458 + 69) % 128;
                return;
            }
            final C13093dp c13093dpM92058 = m92058(strM92386);
            if (c13093dpM92058 != null) {
                m92024(jSONObjectM92029, c13277sM92029, c13277sM92028, new InterfaceC13224il() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.9
                    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13224il
                    /* JADX INFO: renamed from: ﻐ */
                    public final boolean mo92111(View view) {
                        return c13093dpM92058.m92502(C13059ci.m92032(C13059ci.this), C13059ci.this, Collections.singletonList(view)).m92537();
                    }
                });
                return;
            }
            String strM92050 = m92050();
            StringBuilder sb = new StringBuilder();
            sb.append(m92042("\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{69, 22, 0, 7}).intern());
            sb.append(strM92386);
            sb.append(m92012(10 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) (79 - (ViewConfiguration.getEdgeSlop() >> 16)), "\u0016\u0007\u0004\u0005\u0017\r\u0002\u0015\u000b\u0007").intern());
            C13066cp.m92184(strM92050, sb.toString(), null);
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    private void m92024(JSONObject jSONObject, C13277s c13277s, C13277s c13277s2, InterfaceC13224il interfaceC13224il) {
        f97461 = (f97458 + 93) % 128;
        this.f97465.m93407(jSONObject, m92027(c13277s, c13277s2), interfaceC13224il);
        int i3 = f97461 + 61;
        f97458 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 88 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    static /* synthetic */ boolean m92025(Activity activity, List list) {
        int i3 = f97458 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f97461 = i3 % 128;
        if (i3 % 2 != 0) {
            return m92037(activity, list);
        }
        m92037(activity, list);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    private AbstractC13249jj m92026(final List<String> list) {
        AbstractC13249jj abstractC13249jj = new AbstractC13249jj() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.8

            /* JADX INFO: renamed from: ﮐ */
            private static int f97536 = 1;

            /* JADX INFO: renamed from: ﱟ */
            private static int f97537 = 0;

            /* JADX INFO: renamed from: ﱡ */
            private static int f97538 = 121;

            /* JADX INFO: renamed from: ﻐ */
            private static char f97539 = 9106;

            /* JADX INFO: renamed from: ﾇ */
            private static long f97540;

            /* JADX INFO: renamed from: ﾒ */
            private static int f97541;

            /* JADX INFO: renamed from: ﻐ */
            private static String m92104(boolean z2, String str, int i3, int i4, int i5) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (C12995a.f96254) {
                    try {
                        char[] cArr2 = new char[i4];
                        C12995a.f96253 = 0;
                        while (true) {
                            int i6 = C12995a.f96253;
                            if (i6 >= i4) {
                                break;
                            }
                            C12995a.f96251 = cArr[i6];
                            cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                            int i7 = C12995a.f96253;
                            cArr2[i7] = (char) (cArr2[i7] - f97538);
                            C12995a.f96253 = i7 + 1;
                        }
                        if (i5 > 0) {
                            C12995a.f96252 = i5;
                            char[] cArr3 = new char[i4];
                            System.arraycopy(cArr2, 0, cArr3, 0, i4);
                            int i8 = C12995a.f96252;
                            System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                            int i9 = C12995a.f96252;
                            System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                        }
                        if (z2) {
                            char[] cArr4 = new char[i4];
                            C12995a.f96253 = 0;
                            while (true) {
                                int i10 = C12995a.f96253;
                                if (i10 >= i4) {
                                    break;
                                }
                                cArr4[i10] = cArr2[(i4 - i10) - 1];
                                C12995a.f96253 = i10 + 1;
                            }
                            cArr2 = cArr4;
                        }
                        str2 = new String(cArr2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }

            /* JADX INFO: renamed from: ﻛ */
            private static String m92105(String str, String str2, String str3, char c3, int i3) {
                String str4;
                Object charArray = str3;
                if (str3 != null) {
                    charArray = str3.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str2;
                if (str2 != null) {
                    charArray2 = str2.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str;
                if (str != null) {
                    charArray3 = str.toCharArray();
                }
                char[] cArr3 = (char[]) charArray3;
                synchronized (C13239j.f98781) {
                    try {
                        char[] cArr4 = (char[]) cArr.clone();
                        char[] cArr5 = (char[]) cArr3.clone();
                        cArr4[0] = (char) (c3 ^ cArr4[0]);
                        cArr5[2] = (char) (cArr5[2] + ((char) i3));
                        int length = cArr2.length;
                        char[] cArr6 = new char[length];
                        C13239j.f98779 = 0;
                        while (true) {
                            int i4 = C13239j.f98779;
                            if (i4 < length) {
                                int i5 = (i4 + 2) % 4;
                                int i6 = (i4 + 3) % 4;
                                int i7 = cArr4[i4 % 4] * 32718;
                                char c4 = cArr5[i5];
                                char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                                C13239j.f98780 = c5;
                                cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                                cArr4[i6] = c5;
                                int i8 = C13239j.f98779;
                                cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f97540) ^ ((long) f97541)) ^ ((long) f97539));
                                C13239j.f98779 = i8 + 1;
                            } else {
                                str4 = new String(cArr6);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str4;
            }

            /* JADX INFO: renamed from: ﻛ */
            private void m92106(String str, Activity activity) {
                f97536 = (f97537 + 45) % 128;
                m92108(str, Collections.singletonList(activity));
                f97536 = (f97537 + 121) % 128;
            }

            /* JADX INFO: renamed from: ｋ */
            private void m92107(String str, Activity activity, Bundle bundle) {
                List<Object> listAsList;
                int i3 = f97537 + 99;
                f97536 = i3 % 128;
                Object[] objArr = new Object[2];
                if (i3 % 2 == 0) {
                    objArr[1] = activity;
                    objArr[0] = bundle;
                    listAsList = Arrays.asList(objArr);
                } else {
                    objArr[0] = activity;
                    objArr[1] = bundle;
                    listAsList = Arrays.asList(objArr);
                }
                m92108(str, listAsList);
            }

            /* JADX INFO: renamed from: ﾇ */
            private void m92108(final String str, final List<Object> list2) {
                m92109(str, true, list2);
                C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.8.4
                    @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo90808() {
                        AnonymousClass8.m92110(AnonymousClass8.this, str, list2);
                    }
                });
                f97536 = (f97537 + 71) % 128;
            }

            /* JADX INFO: renamed from: ﾇ */
            private void m92109(String str, boolean z2, List<Object> list2) {
                C13059ci c13059ci = C13059ci.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m92105("\u0000\u0000\u0000\u0000", "ꮽ\uef87띠頛鐓꿭ㇹᐫ撱礭嶱髰ꢓ\u1ad2얫梂\ue839颾", "酅㪘舓䇧", (char) (59267 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
                sb.append(str);
                C13059ci.m92044(c13059ci, sb.toString(), z2, false, list2);
                int i3 = f97537 + 113;
                f97536 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 68 / 0;
                }
            }

            /* JADX INFO: renamed from: ﾒ */
            static /* synthetic */ void m92110(AnonymousClass8 anonymousClass8, String str, List list2) {
                f97537 = (f97536 + 27) % 128;
                anonymousClass8.m92109(str, false, list2);
                f97536 = (f97537 + 85) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                if (C13059ci.m92025(activity, list)) {
                    f97537 = (f97536 + 119) % 128;
                    m92107(m92104(true, "\u0007\b�\ufffe\r\ufffa\ufffe\u000bￜ\u0012\r\u0002\u000f\u0002\r￼ￚ", 224 - Color.green(0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 17, 1 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), activity, bundle);
                    f97536 = (f97537 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                f97537 = (f97536 + 99) % 128;
                if (!(!C13059ci.m92025(activity, list))) {
                    int i3 = f97537 + 63;
                    f97536 = i3 % 128;
                    m92106((i3 % 2 == 0 ? m92105("\u0000\u0000\u0000\u0000", "ﬠ\uf536椒ﳛ褐吟枕㕛捚몘\uf830븳ﲑ룋\ue8f6᪈\uee9a॒銻", "߲鱞暆☼", (char) (2168 - (ViewConfiguration.getTapTimeout() / 87)), (-2036572665) / TextUtils.getOffsetBefore("", 1)) : m92105("\u0000\u0000\u0000\u0000", "ﬠ\uf536椒ﳛ褐吟枕㕛捚몘\uf830븳ﲑ룋\ue8f6᪈\uee9a॒銻", "߲鱞暆☼", (char) ((ViewConfiguration.getTapTimeout() >> 16) + 15462), TextUtils.getOffsetBefore("", 0) - 2036572665)).intern(), activity);
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                f97536 = (f97537 + 71) % 128;
                if (C13059ci.m92025(activity, list)) {
                    f97537 = (f97536 + 31) % 128;
                    m92106(m92104(false, "\u000e\u0001\f\u0011￨\ufff9\r\u000b�￼\u0007\u0006\uffd9\ufffb\f\u0001", 224 - MotionEvent.axisFromString(""), Color.blue(0) + 16, TextUtils.indexOf((CharSequence) "", '0', 0) + 11).intern(), activity);
                    f97536 = (f97537 + 107) % 128;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                f97536 = (f97537 + 51) % 128;
                if (C13059ci.m92025(activity, list)) {
                    m92106(m92105("\u0000\u0000\u0000\u0000", "㨈贮ꃍ닓ᛩ酵擼峿\ue23b碠\uea05Ӫ㮶ﻭ㺎ఓ瘛", "獆Ⱐ֛湂", (char) (16900 - TextUtils.indexOf((CharSequence) "", '0')), Gravity.getAbsoluteGravity(0, 0) - 1691606925).intern(), activity);
                }
                int i3 = f97536 + 83;
                f97537 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                f97537 = (f97536 + 73) % 128;
                if (C13059ci.m92025(activity, list)) {
                    f97536 = (f97537 + 87) % 128;
                    m92107(m92104(true, "￼\u0007\ufffa\r\f\u0007￢\ufffe\u000f\ufffa￬\u0012\r\u0002\u000f\u0002\r￼ￚ\u0007\b\ufffe\r\ufffa\r￬\ufffe", View.resolveSizeAndState(0, 0, 0) + 224, View.combineMeasuredStates(0, 0) + 27, 21 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), activity, bundle);
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                int i3 = f97537 + 53;
                f97536 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 71 / 0;
                    if (!C13059ci.m92025(activity, list)) {
                        return;
                    }
                } else if (!C13059ci.m92025(activity, list)) {
                    return;
                }
                int i5 = f97536 + 37;
                f97537 = i5 % 128;
                m92106((i5 % 2 != 0 ? m92104(false, "\u000b￪\u0010\u000b\u0000\r\u0000\u000b\ufffa\uffd8\u0005\u0006\ufffb￼\u000b\t\ufff8", 20710 >>> ImageFormat.getBitsPerPixel(0), 88 / (ViewConfiguration.getWindowTouchSlop() + 8), TextUtils.indexOf("", "", 0, 0) * 59) : m92104(true, "\u000b￪\u0010\u000b\u0000\r\u0000\u000b\ufffa\uffd8\u0005\u0006\ufffb￼\u000b\t\ufff8", 225 - ImageFormat.getBitsPerPixel(0), 17 - (ViewConfiguration.getWindowTouchSlop() >> 8), 12 - TextUtils.indexOf("", "", 0, 0))).intern(), activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                int i3 = f97536 + 21;
                f97537 = i3 % 128;
                if (i3 % 2 != 0) {
                    C13059ci.m92025(activity, list);
                    throw null;
                }
                if (C13059ci.m92025(activity, list)) {
                    m92106(m92105("\u0000\u0000\u0000\u0000", "ꅯ\ue261귽졡牜\ue0d4\uf7c7媏ᐸ耴욪뾖⼙ᱥ\u31eb힇ꚅ", "\ueed1嗬莪뷩", (char) (59779 - (ViewConfiguration.getEdgeSlop() >> 16)), (-1437209362) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern(), activity);
                    f97537 = (f97536 + 61) % 128;
                }
                f97536 = (f97537 + 39) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
            /* JADX INFO: renamed from: ﻐ */
            public final void mo90878(Activity activity) {
                f97537 = (f97536 + 101) % 128;
                m92106(m92104(true, "\b\u000b\u0000\ufffe\u000b\b\uffdf\b￭�\ufffe\u0007\u000b\u000e\r\ufffe￫\t\tￚ\u0007\b�\u0007\u000e", (Process.myPid() >> 22) + 224, TextUtils.getTrimmedLength("") + 25, Color.argb(0, 0, 0, 0) + 22).intern(), activity);
                int i3 = f97536 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
                f97537 = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 12 / 0;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13249jj, com.json.adqualitysdk.sdk.p209i.InterfaceC13245jf
            /* JADX INFO: renamed from: ｋ */
            public final void mo90879(Activity activity) {
                char c3;
                int threadPriority;
                int i3 = f97537 + 119;
                f97536 = i3 % 128;
                int i4 = i3 % 2;
                long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                if (i4 == 0) {
                    c3 = (char) (1 << (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1)));
                    threadPriority = ((Process.getThreadPriority(1) - 75) >> 107) * 1535044435;
                } else {
                    c3 = (char) (1 - (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1)));
                    threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1535044435;
                }
                m92106(m92105("\u0000\u0000\u0000\u0000", "隟ᦎ෮༥\ue2f3쩹흝懚웾㊓覴ฆ擠⛐ࡄ㔼묟ක㥊⎖놚", "取绫ᱛ訪", c3, threadPriority).intern(), activity);
            }
        };
        f97458 = (f97461 + 31) % 128;
        return abstractC13249jj;
    }

    /* JADX INFO: renamed from: ｋ */
    private C13277s m92027(final C13277s c13277s, final C13277s c13277s2) {
        f97461 = (f97458 + 101) % 128;
        if (c13277s == null) {
            c13277s = new C13277s();
            f97461 = (f97458 + 9) % 128;
        }
        if (c13277s2 == null) {
            c13277s2 = new C13277s();
        }
        C13277s c13277s3 = new C13277s() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.20
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﻐ */
            public final void mo92071(JSONObject jSONObject, View view, Activity activity) {
                c13277s2.mo92071(jSONObject, view, activity);
                C13278t.m93387(new j.AnonymousClass1(c13277s, jSONObject, view, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo90781(JSONObject jSONObject, View view, Activity activity) {
                mo90781(jSONObject, view, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﻛ */
            public final void mo90789(JSONObject jSONObject, View view, Activity activity) {
                c13277s2.mo90789(jSONObject, view, activity);
                C13278t.m93387(new d.AnonymousClass3(c13277s, jSONObject, view, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92072(JSONObject jSONObject, View view, Object obj, Activity activity) {
                c13277s2.mo92072(jSONObject, view, obj, activity);
                C13278t.m93387(new a.AnonymousClass2(c13277s, jSONObject, view, obj, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92068(JSONObject jSONObject, View view, Activity activity) {
                mo92068(jSONObject, view, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92069(JSONObject jSONObject, View view, Object obj, Activity activity) {
                mo92069(jSONObject, view, obj, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ｋ */
            public final void mo92075(JSONObject jSONObject, View view, Activity activity) {
                c13277s2.mo92075(jSONObject, view, activity);
                C13278t.m93387(new f.AnonymousClass1(c13277s, jSONObject, view, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92071(JSONObject jSONObject, View view, Activity activity) {
                mo92071(jSONObject, view, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92072(JSONObject jSONObject, View view, Object obj, Activity activity) {
                mo92072(jSONObject, view, obj, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90781(JSONObject jSONObject, View view, Activity activity) {
                c13277s2.mo90781(jSONObject, view, activity);
                C13278t.m93387(new e.AnonymousClass3(c13277s, jSONObject, view, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾇ */
            public final void mo92069(JSONObject jSONObject, View view, Object obj, Activity activity) {
                c13277s2.mo92069(jSONObject, view, obj, activity);
                C13278t.m93387(new h.AnonymousClass3(c13277s, jSONObject, view, obj, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo92075(JSONObject jSONObject, View view, Activity activity) {
                mo92075(jSONObject, view, activity);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92068(JSONObject jSONObject, View view, Activity activity) {
                c13277s2.mo92068(jSONObject, view, activity);
                C13278t.m93387(new c.AnonymousClass4(c13277s, jSONObject, view, activity));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92077(JSONObject jSONObject, View view, Object obj, Activity activity) {
                c13277s2.mo92077(jSONObject, view, obj, activity);
                C13278t.m93387(new b.AnonymousClass1(c13277s, jSONObject, view, obj, activity));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo90789(JSONObject jSONObject, View view, Activity activity) {
                mo90789(jSONObject, view, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* bridge */ /* synthetic */ void mo92077(JSONObject jSONObject, View view, Object obj, Activity activity) {
                mo92077(jSONObject, view, obj, activity);
            }
        };
        f97458 = (f97461 + 29) % 128;
        return c13277s3;
    }

    /* JADX INFO: renamed from: ｋ */
    private C13277s m92028(final boolean z2) {
        C13277s c13277s = new C13277s() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.14

            /* JADX INFO: renamed from: ﱡ */
            private static int f97496 = 1;

            /* JADX INFO: renamed from: ﻏ */
            private static int f97497 = 0;

            /* JADX INFO: renamed from: ﻐ */
            private static char f97498 = 0;

            /* JADX INFO: renamed from: ｋ */
            private static int f97499 = 0;

            /* JADX INFO: renamed from: ﾇ */
            private static long f97500 = 2105411626305940548L;

            /* JADX INFO: renamed from: ﻐ */
            private void m92090(String str, JSONObject jSONObject, View view, Object obj, Activity activity) {
                C13059ci c13059ci = C13059ci.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m92091("汄ᯱ\uecb8ᴷ", "䦸湼跟뿕䷣త搎軾듆\ueff1뿗ﴗ᭳ᰢ쀵", "㩭㢱⤱\uf188", (char) (34857 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 825798970 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern());
                sb.append(str);
                C13059ci.m92044(c13059ci, sb.toString(), z2, false, Arrays.asList(jSONObject, view, obj, activity));
                int i3 = f97497 + 107;
                f97496 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }

            /* JADX INFO: renamed from: ﾒ */
            private static String m92091(String str, String str2, String str3, char c3, int i3) {
                String str4;
                Object charArray = str3;
                if (str3 != null) {
                    charArray = str3.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                Object charArray2 = str2;
                if (str2 != null) {
                    charArray2 = str2.toCharArray();
                }
                char[] cArr2 = (char[]) charArray2;
                Object charArray3 = str;
                if (str != null) {
                    charArray3 = str.toCharArray();
                }
                char[] cArr3 = (char[]) charArray3;
                synchronized (C13239j.f98781) {
                    try {
                        char[] cArr4 = (char[]) cArr.clone();
                        char[] cArr5 = (char[]) cArr3.clone();
                        cArr4[0] = (char) (c3 ^ cArr4[0]);
                        cArr5[2] = (char) (cArr5[2] + ((char) i3));
                        int length = cArr2.length;
                        char[] cArr6 = new char[length];
                        C13239j.f98779 = 0;
                        while (true) {
                            int i4 = C13239j.f98779;
                            if (i4 < length) {
                                int i5 = (i4 + 2) % 4;
                                int i6 = (i4 + 3) % 4;
                                int i7 = cArr4[i4 % 4] * 32718;
                                char c4 = cArr5[i5];
                                char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                                C13239j.f98780 = c5;
                                cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                                cArr4[i6] = c5;
                                int i8 = C13239j.f98779;
                                cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f97500) ^ ((long) f97499)) ^ ((long) f97498));
                                C13239j.f98779 = i8 + 1;
                            } else {
                                str4 = new String(cArr6);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str4;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﻐ */
            public final void mo92071(JSONObject jSONObject, View view, Activity activity) {
                char c3;
                long packedPositionForChild;
                int i3 = f97496 + 69;
                f97497 = i3 % 128;
                if (i3 % 2 != 0) {
                    ViewConfiguration.getZoomControlsTimeout();
                    c3 = (char) 0;
                    packedPositionForChild = ExpandableListView.getPackedPositionForChild(0, 1);
                } else {
                    c3 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    packedPositionForChild = ExpandableListView.getPackedPositionForChild(0, 0);
                }
                m92090(m92091("汄ᯱ\uecb8ᴷ", "ꮄ啫밓╍ྴ䢤૩좥ｄ⟦틜", "鈧잝\uf582ꓷ", c3, (packedPositionForChild > 0L ? 1 : (packedPositionForChild == 0L ? 0 : -1)) - 2100847213).intern(), jSONObject, view, null, activity);
                int i4 = f97497 + BuildConfig.API_LEVEL;
                f97496 = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo90781(JSONObject jSONObject, View view, Activity activity) {
                int i3 = f97497 + 27;
                f97496 = i3 % 128;
                int i4 = i3 % 2;
                mo90781(jSONObject, view, activity);
                if (i4 == 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﻛ */
            public final void mo90789(JSONObject jSONObject, View view, Activity activity) {
                f97497 = (f97496 + 53) % 128;
                m92090(m92091("汄ᯱ\uecb8ᴷ", "ܒ헯径嘳憟千珃ᦜ㭉㛻끲䫱얰ﶓ짝쥮", "䨚\ueb04\uf703嚧", (char) (42998 - TextUtils.lastIndexOf("", '0', 0, 0)), ViewConfiguration.getJumpTapTimeout() >> 16).intern(), jSONObject, view, null, activity);
                f97497 = (f97496 + 59) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92072(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i3 = f97496 + 9;
                f97497 = i3 % 128;
                m92090((i3 % 2 != 0 ? m92091("汄ᯱ\uecb8ᴷ", "빩듇ݛꗈ뉶쪹ཽ\udaf4䄼嚖ᓪᒈ殷\udbed▕", "ゼ\ue7d1麞堞", (char) (9025 % (Process.myTid() % 39)), (-1628974800) % ExpandableListView.getPackedPositionGroup(1L)) : m92091("汄ᯱ\uecb8ᴷ", "빩듇ݛꗈ뉶쪹ཽ\udaf4䄼嚖ᓪᒈ殷\udbed▕", "ゼ\ue7d1麞堞", (char) (7838 - (Process.myTid() >> 22)), ExpandableListView.getPackedPositionGroup(0L) - 1628974800)).intern(), jSONObject, view, obj, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92068(JSONObject jSONObject, View view, Activity activity) {
                f97497 = (f97496 + 81) % 128;
                mo92068(jSONObject, view, activity);
                f97496 = (f97497 + 53) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92069(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i3 = f97496 + BuildConfig.API_LEVEL;
                f97497 = i3 % 128;
                int i4 = i3 % 2;
                mo92069(jSONObject, view, obj, activity);
                if (i4 != 0) {
                    int i5 = 35 / 0;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ｋ */
            public final void mo92075(JSONObject jSONObject, View view, Activity activity) {
                char maximumDrawingCacheSize;
                int fadingEdgeLength;
                int i3 = f97496 + 15;
                f97497 = i3 % 128;
                if (i3 % 2 != 0) {
                    maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() + 25);
                    fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() - 106;
                } else {
                    maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() >> 16;
                }
                m92090(m92091("汄ᯱ\uecb8ᴷ", "돝\u0092ாᄟ뼽詉渀〛䇌鄆\uf120찾", "땄鑖뒾㜎", maximumDrawingCacheSize, fadingEdgeLength).intern(), jSONObject, view, null, activity);
                int i4 = f97497 + 19;
                f97496 = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92071(JSONObject jSONObject, View view, Activity activity) {
                f97496 = (f97497 + 35) % 128;
                mo92071(jSONObject, view, activity);
                int i3 = f97496 + 59;
                f97497 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92072(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f97496 = (f97497 + 53) % 128;
                mo92072(jSONObject, view, obj, activity);
                int i3 = f97496 + 43;
                f97497 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90781(JSONObject jSONObject, View view, Activity activity) {
                char c3;
                int iIndexOf;
                int i3 = f97496 + 83;
                f97497 = i3 % 128;
                if (i3 % 2 != 0) {
                    c3 = (char) (0 % (AudioTrack.getMaxVolume() > 2.0f ? 1 : (AudioTrack.getMaxVolume() == 2.0f ? 0 : -1)));
                    iIndexOf = TextUtils.indexOf((CharSequence) "", 'r', 0, 0) * 1713792423;
                } else {
                    c3 = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                    iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1713792423;
                }
                m92090(m92091("汄ᯱ\uecb8ᴷ", "\ue17c妮롵剷鈧\uddfc恡◭틯\uf297碨", "ꛣ♥뉦䑔", c3, iIndexOf).intern(), jSONObject, view, null, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾇ */
            public final void mo92069(JSONObject jSONObject, View view, Object obj, Activity activity) {
                char cKeyCodeFromString;
                int iIndexOf;
                int i3 = f97496 + 5;
                f97497 = i3 % 128;
                if (i3 % 2 != 0) {
                    cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                    iIndexOf = TextUtils.indexOf((CharSequence) "", 'j');
                } else {
                    cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                    iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 1;
                }
                m92090(m92091("汄ᯱ\uecb8ᴷ", "䳹ꂶ䋢乂䓷楙⧭\udcd1\ue802憎ꚷ秚埦\uf838\ue7d3㨣խﵶ칢\u09d3", "\ue7ac\uf313炕騡", cKeyCodeFromString, iIndexOf).intern(), jSONObject, view, obj, activity);
                int i4 = f97496 + 53;
                f97497 = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo92075(JSONObject jSONObject, View view, Activity activity) {
                int i3 = f97497 + 63;
                f97496 = i3 % 128;
                int i4 = i3 % 2;
                mo92075(jSONObject, view, activity);
                if (i4 == 0) {
                    throw null;
                }
                f97496 = (f97497 + 83) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92068(JSONObject jSONObject, View view, Activity activity) {
                f97497 = (f97496 + 85) % 128;
                m92090(m92091("汄ᯱ\uecb8ᴷ", "堫萓蹏婍郾㓒ͻ憸", "宦躀옌\uec78", (char) (Process.myTid() >> 22), ViewConfiguration.getDoubleTapTimeout() >> 16).intern(), jSONObject, view, null, activity);
                f97497 = (f97496 + 47) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13277s
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92077(JSONObject jSONObject, View view, Object obj, Activity activity) {
                int i3 = f97496 + 57;
                f97497 = i3 % 128;
                m92090((i3 % 2 != 0 ? m92091("汄ᯱ\uecb8ᴷ", "붘ㇴꞔ錝欓\ue785㧈錂\u135b", "虚\u1adf垿Ώ", (char) KeyEvent.keyCodeFromString(""), (-1088757882) % (ViewConfiguration.getScrollBarFadeDuration() / 42)) : m92091("汄ᯱ\uecb8ᴷ", "붘ㇴꞔ錝欓\ue785㧈錂\u135b", "虚\u1adf垿Ώ", (char) KeyEvent.keyCodeFromString(""), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 1088757882)).intern(), jSONObject, view, obj, activity);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo90789(JSONObject jSONObject, View view, Activity activity) {
                f97496 = (f97497 + 93) % 128;
                mo90789(jSONObject, view, activity);
                int i3 = f97497 + 81;
                f97496 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13277s, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* bridge */ /* synthetic */ void mo92077(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f97497 = (f97496 + 21) % 128;
                mo92077(jSONObject, view, obj, activity);
                f97496 = (f97497 + 37) % 128;
            }
        };
        int i3 = f97458 + 121;
        f97461 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 8 / 0;
        }
        return c13277s;
    }

    /* JADX INFO: renamed from: ｋ */
    private JSONObject m92029(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(m92042("\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001", false, new int[]{TsExtractor.TS_STREAM_TYPE_DTS, 8, 0, 0}).intern());
        jSONObject.remove(m92042("\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001", false, new int[]{TsExtractor.TS_STREAM_TYPE_DTS, 8, 0, 0}).intern());
        if (!(!jSONObject.optBoolean(m92012((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 7, (byte) (Color.blue(0) + 6), "\t\u000b\u0013\u0005\u0010\u0001\u001b\u0006").intern()))) {
            int i3 = f97458 + 27;
            f97461 = i3 % 128;
            if (i3 % 2 == 0) {
                m92007();
                throw null;
            }
            C13091dn c13091dnM92007 = m92007();
            if (c13091dnM92007 != null) {
                if (!TextUtils.isEmpty(c13091dnM92007.m92492())) {
                    jSONObject.remove(m92012(8 - TextUtils.getOffsetBefore("", 0), (byte) (6 - View.getDefaultSize(0, 0)), "\t\u000b\u0013\u0005\u0010\u0001\u001b\u0006").intern());
                    try {
                        String strIntern = m92042("\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001", false, new int[]{146, 10, 8, 0}).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(strOptString);
                        sb.append(c13091dnM92007.m92492());
                        jSONObject.put(strIntern, sb.toString());
                        f97461 = (f97458 + 15) % 128;
                    } catch (JSONException unused) {
                    }
                }
                if (c13091dnM92007.m92488()) {
                    try {
                        jSONObject.put(m92012(TextUtils.lastIndexOf("", '0', 0) + 11, (byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 13), "\u0015\b\u0007\u001f\u001c\u0002\u0006\u0011\u001b\u0006").intern(), true);
                    } catch (JSONException unused2) {
                    }
                }
            }
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            int i4 = f97458 + 75;
            f97461 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 45 / 0;
                if (!m92021(jSONObject, itKeys.next())) {
                    f97458 = (f97461 + 75) % 128;
                    return null;
                }
            } else if (!m92021(jSONObject, itKeys.next())) {
                f97458 = (f97461 + 75) % 128;
                return null;
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92030(C13084dg c13084dg) {
        int i3 = f97461 + BuildConfig.API_LEVEL;
        f97458 = i3 % 128;
        InterfaceC13228ip interfaceC13228ip = null;
        if (i3 % 2 != 0) {
            m92029(c13084dg.m92389());
            throw null;
        }
        JSONObject jSONObjectM92029 = m92029(c13084dg.m92389());
        if (jSONObjectM92029 != null) {
            f97461 = (f97458 + 125) % 128;
            final String strM92385 = c13084dg.m92385();
            if (!TextUtils.isEmpty(strM92385)) {
                final C13093dp c13093dpM92058 = m92058(strM92385);
                if (c13093dpM92058 != null) {
                    interfaceC13228ip = new InterfaceC13228ip() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.4

                        /* JADX INFO: renamed from: ﮐ */
                        private static int f97522 = 0;

                        /* JADX INFO: renamed from: ﱟ */
                        private static boolean f97523 = true;

                        /* JADX INFO: renamed from: ﱡ */
                        private static boolean f97524 = true;

                        /* JADX INFO: renamed from: ﻏ */
                        private static int f97525 = 1;

                        /* JADX INFO: renamed from: ﻛ */
                        private static char[] f97526 = {248, 267, 275, 277, 282, 231, 266, 242, 271, 281, 276, 280, 235, 198, 269, 285, 264, 252, 268};

                        /* JADX INFO: renamed from: ﾒ */
                        private static int f97527 = 166;

                        /* JADX INFO: renamed from: ﻛ */
                        private static String m92102(String str, int[] iArr, int i4, String str2) throws UnsupportedEncodingException {
                            Object bytes = str2;
                            if (str2 != null) {
                                bytes = str2.getBytes("ISO-8859-1");
                            }
                            byte[] bArr = (byte[]) bytes;
                            Object charArray = str;
                            if (str != null) {
                                charArray = str.toCharArray();
                            }
                            char[] cArr = (char[]) charArray;
                            synchronized (C13273o.f99039) {
                                try {
                                    char[] cArr2 = f97526;
                                    int i5 = f97527;
                                    if (f97524) {
                                        int length = bArr.length;
                                        C13273o.f99038 = length;
                                        char[] cArr3 = new char[length];
                                        C13273o.f99037 = 0;
                                        while (C13273o.f99037 < C13273o.f99038) {
                                            int i6 = C13273o.f99037;
                                            int i7 = C13273o.f99038 - 1;
                                            int i8 = C13273o.f99037;
                                            cArr3[i6] = (char) (cArr2[bArr[i7 - i8] + i4] - i5);
                                            C13273o.f99037 = i8 + 1;
                                        }
                                        return new String(cArr3);
                                    }
                                    if (f97523) {
                                        int length2 = cArr.length;
                                        C13273o.f99038 = length2;
                                        char[] cArr4 = new char[length2];
                                        C13273o.f99037 = 0;
                                        while (C13273o.f99037 < C13273o.f99038) {
                                            int i9 = C13273o.f99037;
                                            int i10 = C13273o.f99038 - 1;
                                            int i11 = C13273o.f99037;
                                            cArr4[i9] = (char) (cArr2[cArr[i10 - i11] - i4] - i5);
                                            C13273o.f99037 = i11 + 1;
                                        }
                                        return new String(cArr4);
                                    }
                                    int length3 = iArr.length;
                                    C13273o.f99038 = length3;
                                    char[] cArr5 = new char[length3];
                                    C13273o.f99037 = 0;
                                    while (C13273o.f99037 < C13273o.f99038) {
                                        int i12 = C13273o.f99037;
                                        int i13 = C13273o.f99038 - 1;
                                        int i14 = C13273o.f99037;
                                        cArr5[i12] = (char) (cArr2[iArr[i13 - i14] - i4] - i5);
                                        C13273o.f99037 = i14 + 1;
                                    }
                                    return new String(cArr5);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }

                        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13228ip
                        /* JADX INFO: renamed from: ﾒ */
                        public final List<WebView> mo92103(Object obj) {
                            f97522 = (f97525 + 3) % 128;
                            try {
                                List<WebView> list = (List) c13093dpM92058.m92502(C13059ci.m92032(C13059ci.this), C13059ci.this, Collections.singletonList(obj)).m92538();
                                f97522 = (f97525 + 55) % 128;
                                return list;
                            } catch (Exception unused) {
                                String strIntern = m92102(null, null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "\u008c\u0082\u008b\u0082\u0085\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern();
                                StringBuilder sb = new StringBuilder();
                                sb.append(m92102(null, null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u008e\u0083\u0084\u008c\u0093\u008e\u008a\u0090\u0082\u0089\u0092\u0091\u0082\u0090\u008e\u008f\u008b\u0089\u0085\u0085\u0082\u008f\u008e\u008c\u0084\u008c\u008c\u008d").intern());
                                sb.append(strM92385);
                                C13270l.m93301(strIntern, sb.toString());
                                return null;
                            }
                        }
                    };
                    f97458 = (f97461 + 9) % 128;
                } else {
                    String strM92050 = m92050();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m92042("\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{69, 22, 0, 7}).intern());
                    sb.append(strM92385);
                    sb.append(m92012(TextUtils.getCapsMode("", 0, 0) + 10, (byte) (79 - (ViewConfiguration.getTouchSlop() >> 8)), "\u0016\u0007\u0004\u0005\u0017\r\u0002\u0015\u000b\u0007").intern());
                    C13066cp.m92184(strM92050, sb.toString(), null);
                }
            }
            m92047(jSONObjectM92029, m92011(false), m92011(true), interfaceC13228ip);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private void m92031(final String str, final List<Object> list) {
        C13278t.m93387(new AbstractC13219ig() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.1
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13059ci.m92044(C13059ci.this, str, false, false, list);
            }
        });
        C13278t.m93389(new AbstractC13219ig() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.10
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13059ci.m92044(C13059ci.this, str, true, false, list);
            }
        });
        m92016(new AbstractC13219ig() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.6
            @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
            /* JADX INFO: renamed from: ｋ */
            public final void mo90808() {
                C13059ci.m92044(C13059ci.this, str, false, true, list);
            }
        }, true);
        f97461 = (f97458 + 9) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ C13094dq m92032(C13059ci c13059ci) {
        int i3 = f97461;
        f97458 = (i3 + 95) % 128;
        C13094dq c13094dq = c13059ci.f97472;
        f97458 = (i3 + 25) % 128;
        return c13094dq;
    }

    /* JADX INFO: renamed from: ﾇ */
    private C13281w m92033(final boolean z2) {
        C13281w c13281w = new C13281w() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.13

            /* JADX INFO: renamed from: ﮐ */
            private static int f97487 = 1;

            /* JADX INFO: renamed from: ﱟ */
            private static byte[] f97488 = {-74, -1, -20, Ascii.CAN, -11, -4, -3, 10, 37, -32, 3, -69, -17, -2, -4, 51, -31, -1, -20, Ascii.CAN, -11, -4, -3, 10, 37, -32, 3, -76, -1, -6, 8, -6, -3, 41, -33, 3, -70, 41, -35, -2, -3, 44, -30, -1, -6, 8, -6, -3, 41, -33, 3, -77, -1, -14, 4, 3, 41, -33, 3, -73, -1, -3, 5, 2, -19, 0, 51, -54, Ascii.DC2, -4, -13, -65, 6, 9, -17, 49, -47, 6, 9, -4, -3, 41, -34, -8, -2, -3, 10, 37, -31, -3, -18, -74, 6, 9, -17, 49, -40, -2, -5, 1, -2, Ascii.DC2, -68, -68, Ascii.f52480CR, -9, 9, -15, 1, 10, Ascii.f52484GS, -24, 35, -54, 8, Ascii.f52493VT, -10, 5, Ascii.DC2};

            /* JADX INFO: renamed from: ﱡ */
            private static short[] f97489 = null;

            /* JADX INFO: renamed from: ﺙ */
            private static int f97490 = 0;

            /* JADX INFO: renamed from: ﻐ */
            private static int f97491 = -595225998;

            /* JADX INFO: renamed from: ﻛ */
            private static int f97492 = -1828964361;

            /* JADX INFO: renamed from: ｋ */
            private static int f97493 = 85;

            /* JADX INFO: renamed from: ﾇ */
            private static String m92088(int i3, int i4, int i5, short s2, byte b3) {
                String string;
                synchronized (C13271m.f99031) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int i6 = f97493;
                        int i7 = i5 + i6;
                        int i8 = i7 == -1 ? 1 : 0;
                        if (i8 != 0) {
                            byte[] bArr = f97488;
                            i7 = bArr != null ? (byte) (bArr[f97492 + i4] + i6) : (short) (f97489[f97492 + i4] + i6);
                        }
                        if (i7 > 0) {
                            C13271m.f99036 = ((i4 + i7) - 2) + f97492 + i8;
                            C13271m.f99032 = b3;
                            char c3 = (char) (i3 + f97491);
                            C13271m.f99033 = c3;
                            sb.append(c3);
                            C13271m.f99035 = C13271m.f99033;
                            C13271m.f99034 = 1;
                            while (C13271m.f99034 < i7) {
                                byte[] bArr2 = f97488;
                                if (bArr2 != null) {
                                    int i9 = C13271m.f99036;
                                    C13271m.f99036 = i9 - 1;
                                    C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                                } else {
                                    short[] sArr = f97489;
                                    int i10 = C13271m.f99036;
                                    C13271m.f99036 = i10 - 1;
                                    C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                                }
                                sb.append(C13271m.f99033);
                                C13271m.f99035 = C13271m.f99033;
                                C13271m.f99034++;
                            }
                        }
                        string = sb.toString();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return string;
            }

            /* JADX INFO: renamed from: ﾇ */
            private void m92089(String str, JSONObject jSONObject, WebView webView, Object obj, View view) {
                C13059ci c13059ci = C13059ci.this;
                StringBuilder sb = new StringBuilder();
                sb.append(m92088(TextUtils.lastIndexOf("", '0', 0) + 595226086, (ViewConfiguration.getJumpTapTimeout() >> 16) + 1828964463, (-85) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (short) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (byte) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0))).intern());
                sb.append(str);
                C13059ci.m92044(c13059ci, sb.toString(), z2, false, Arrays.asList(jSONObject, webView, obj, view));
                int i3 = f97487 + 9;
                f97490 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻐ */
            public final void mo92068(JSONObject jSONObject, WebView webView, View view) {
                f97487 = (f97490 + 119) % 128;
                m92089(m92088(ExpandableListView.getPackedPositionGroup(0L) + 595226095, 1828964412 - Color.alpha(0), (-85) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (short) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) (Process.myTid() >> 22)).intern(), jSONObject, webView, (Object) null, view);
                int i3 = f97490 + 9;
                f97487 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻐ */
            public final void mo92077(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f97490 = (f97487 + 55) % 128;
                m92089(m92088(595226095 - TextUtils.getTrimmedLength(""), 1828964389 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (-86) - TextUtils.getTrimmedLength(""), (short) (AndroidCharacter.getMirror('0') - '0'), (byte) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))).intern(), jSONObject, webView, obj, view);
                int i3 = f97487 + 77;
                f97490 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo90781(JSONObject jSONObject, WebView webView, View view) {
                f97487 = (f97490 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
                mo90781(jSONObject, webView, view);
                f97487 = (f97490 + 33) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92071(JSONObject jSONObject, WebView webView, View view) {
                f97490 = (f97487 + 35) % 128;
                m92089(m92088(Drawable.resolveOpacity(0, 0) + 595226097, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1828964452, (-86) - (ViewConfiguration.getTapTimeout() >> 16), (short) (ViewConfiguration.getTapTimeout() >> 16), (byte) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), jSONObject, webView, (Object) null, view);
                int i3 = f97490 + 67;
                f97487 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 8 / 0;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92072(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f97487 = (f97490 + 73) % 128;
                m92089(m92088(View.resolveSize(0, 0) + 595226095, KeyEvent.getDeadChar(0, 0) + 1828964397, Color.red(0) - 86, (short) (ViewConfiguration.getTapTimeout() >> 16), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1)).intern(), jSONObject, webView, obj, view);
                int i3 = f97490 + 31;
                f97487 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92068(JSONObject jSONObject, WebView webView, View view) {
                f97490 = (f97487 + 87) % 128;
                mo92068(jSONObject, webView, view);
                f97487 = (f97490 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92069(JSONObject jSONObject, WebView webView, Object obj, View view) {
                int i3 = f97490 + 89;
                f97487 = i3 % 128;
                int i4 = i3 % 2;
                mo92069(jSONObject, webView, obj, view);
                if (i4 == 0) {
                    throw null;
                }
                f97487 = (f97490 + 3) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ｋ */
            public final void mo90781(JSONObject jSONObject, WebView webView, View view) {
                f97487 = (f97490 + 101) % 128;
                m92089(m92088(595226095 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1828964362 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (-87) - TextUtils.indexOf((CharSequence) "", '0', 0), (short) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), (byte) TextUtils.indexOf("", "", 0)).intern(), jSONObject, webView, (Object) null, view);
                int i3 = f97487 + 57;
                f97490 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92071(JSONObject jSONObject, WebView webView, View view) {
                int i3 = f97490 + 19;
                f97487 = i3 % 128;
                int i4 = i3 % 2;
                mo92071(jSONObject, webView, view);
                if (i4 == 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92072(JSONObject jSONObject, WebView webView, Object obj, View view) {
                int i3 = f97490 + 51;
                f97487 = i3 % 128;
                int i4 = i3 % 2;
                mo92072(jSONObject, webView, obj, view);
                if (i4 == 0) {
                    throw null;
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90789(JSONObject jSONObject, WebView webView, View view) {
                f97487 = (f97490 + 13) % 128;
                m92089(m92088((ViewConfiguration.getScrollBarSize() >> 8) + 595226095, 1828964373 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (-86) - View.MeasureSpec.getSize(0), (short) View.MeasureSpec.makeMeasureSpec(0, 0), (byte) (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), jSONObject, webView, (Object) null, view);
                f97487 = (f97490 + 19) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﾇ */
            public final void mo92069(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f97487 = (f97490 + 37) % 128;
                m92089(m92088(595226117 - View.MeasureSpec.getMode(0), ImageFormat.getBitsPerPixel(0) + 1828964433, (-86) - ExpandableListView.getPackedPositionGroup(0L), (short) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (byte) ((Process.getThreadPriority(0) + 20) >> 6)).intern(), jSONObject, webView, obj, view);
                f97487 = (f97490 + 39) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo92075(JSONObject jSONObject, WebView webView, View view) {
                f97490 = (f97487 + 13) % 128;
                mo92075(jSONObject, webView, view);
                f97490 = (f97487 + BuildConfig.API_LEVEL) % 128;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92075(JSONObject jSONObject, WebView webView, View view) {
                f97487 = (f97490 + 13) % 128;
                m92089(m92088(595226115 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1828964420, (-86) - TextUtils.indexOf("", ""), (short) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), (byte) ExpandableListView.getPackedPositionGroup(0L)).intern(), jSONObject, webView, (Object) null, view);
                f97490 = (f97487 + 5) % 128;
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo90789(JSONObject jSONObject, WebView webView, View view) {
                int i3 = f97487 + 85;
                f97490 = i3 % 128;
                int i4 = i3 % 2;
                mo90789(jSONObject, webView, view);
                if (i4 != 0) {
                    throw null;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo92077(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f97487 = (f97490 + 91) % 128;
                mo92077(jSONObject, webView, obj, view);
                int i3 = f97490 + 105;
                f97487 = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }
        };
        f97458 = (f97461 + 121) % 128;
        return c13281w;
    }

    /* JADX INFO: renamed from: ﾇ */
    private String m92034(String str) {
        Class clsM91215 = m92057().m91215(C13267kb.m93251(str, m92042("\u0000\u0001\u0001\u0001\u0000\u0000", false, new int[]{PsExtractor.AUDIO_STREAM, 6, 92, 0}).intern()));
        if (clsM91215 != null) {
            f97458 = (f97461 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
            return clsM91215.getName();
        }
        f97458 = (f97461 + 17) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ */
    private JSONObject m92035(JSONObject jSONObject) {
        f97461 = (f97458 + 71) % 128;
        JSONObject jSONObjectM92051 = m92051();
        C13263jx.m93210(jSONObjectM92051, jSONObject);
        int i3 = f97461 + 45;
        f97458 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 82 / 0;
        }
        return jSONObjectM92051;
    }

    /* JADX INFO: renamed from: ﾇ */
    static /* synthetic */ void m92036(C13059ci c13059ci, AbstractC13219ig abstractC13219ig, boolean z2) {
        f97458 = (f97461 + 97) % 128;
        c13059ci.m92016(abstractC13219ig, z2);
        int i3 = f97461 + 45;
        f97458 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static boolean m92037(Activity activity, List<String> list) {
        f97461 = (f97458 + 43) % 128;
        if (list.isEmpty()) {
            return true;
        }
        int i3 = f97461 + BuildConfig.API_LEVEL;
        f97458 = i3 % 128;
        int i4 = i3 % 2;
        boolean zContains = list.contains(activity.getClass().getName());
        if (i4 != 0) {
            int i5 = 25 / 0;
            if (zContains) {
                return true;
            }
        } else if (zContains) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static boolean m92038(C13084dg c13084dg) {
        f97458 = (f97461 + 19) % 128;
        List listMo90964 = AbstractC13011ao.m90959().mo90964();
        ISAdQualityAdType iSAdQualityAdTypeM92388 = c13084dg.m92388();
        if (listMo90964 != null) {
            int i3 = f97458 + 3;
            f97461 = i3 % 128;
            if (i3 % 2 == 0) {
                ISAdQualityAdType iSAdQualityAdType = ISAdQualityAdType.UNKNOWN;
                throw null;
            }
            if (iSAdQualityAdTypeM92388 != ISAdQualityAdType.UNKNOWN) {
                int i4 = f97458 + 43;
                f97461 = i4 % 128;
                if (i4 % 2 == 0) {
                    listMo90964.contains(iSAdQualityAdTypeM92388);
                    throw null;
                }
                if (listMo90964.contains(iSAdQualityAdTypeM92388)) {
                    return false;
                }
                int i5 = f97458 + 11;
                f97461 = i5 % 128;
                return i5 % 2 != 0;
            }
        }
        int i6 = f97458 + 35;
        f97461 = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    private InterfaceC13253jn m92039(final List<String> list) {
        InterfaceC13253jn interfaceC13253jn = new InterfaceC13253jn() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.2

            /* JADX INFO: renamed from: ﻐ */
            private static int[] f97506 = {1810816803, 277670592, 285699252, -566553941, -1215565696, -1405079118, -1974214853, 2057077208, 340898090, 882704105, 765213783, -340045117, -1177514833, 1157550838, -566716485, -2066030009, 1923867270, -1425434149};

            /* JADX INFO: renamed from: ｋ */
            private static int f97507 = 1;

            /* JADX INFO: renamed from: ﾒ */
            private static int f97508;

            /* JADX INFO: renamed from: ﻛ */
            private static String m92100(int[] iArr, int i3) {
                String str;
                synchronized (C13104e.f98024) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[iArr.length << 1];
                        int[] iArr2 = (int[]) f97506.clone();
                        C13104e.f98023 = 0;
                        while (true) {
                            int i4 = C13104e.f98023;
                            if (i4 < iArr.length) {
                                int i5 = iArr[i4];
                                char c3 = (char) (i5 >> 16);
                                cArr[0] = c3;
                                char c4 = (char) i5;
                                cArr[1] = c4;
                                char c5 = (char) (iArr[i4 + 1] >> 16);
                                cArr[2] = c5;
                                char c6 = (char) iArr[i4 + 1];
                                cArr[3] = c6;
                                C13104e.f98022 = (c3 << 16) + c4;
                                C13104e.f98025 = (c5 << 16) + c6;
                                C13104e.m92554(iArr2);
                                for (int i6 = 0; i6 < 16; i6++) {
                                    int i7 = C13104e.f98022 ^ iArr2[i6];
                                    C13104e.f98022 = i7;
                                    C13104e.f98025 = C13104e.m92553(i7) ^ C13104e.f98025;
                                    int i8 = C13104e.f98022;
                                    C13104e.f98022 = C13104e.f98025;
                                    C13104e.f98025 = i8;
                                }
                                int i9 = C13104e.f98022;
                                C13104e.f98022 = C13104e.f98025;
                                C13104e.f98025 = i9;
                                C13104e.f98025 = i9 ^ iArr2[16];
                                C13104e.f98022 ^= iArr2[17];
                                int i10 = C13104e.f98023;
                                int i11 = C13104e.f98022;
                                cArr[0] = (char) (i11 >>> 16);
                                cArr[1] = (char) i11;
                                int i12 = C13104e.f98025;
                                cArr[2] = (char) (i12 >>> 16);
                                cArr[3] = (char) i12;
                                C13104e.m92554(iArr2);
                                int i13 = C13104e.f98023;
                                cArr2[i13 << 1] = cArr[0];
                                cArr2[(i13 << 1) + 1] = cArr[1];
                                cArr2[(i13 << 1) + 2] = cArr[2];
                                cArr2[(i13 << 1) + 3] = cArr[3];
                                C13104e.f98023 = i13 + 2;
                            } else {
                                str = new String(cArr2, 0, i3);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            }

            /* JADX INFO: renamed from: ｋ */
            private void m92101(String str, final Activity activity, List<String> list2) {
                int i3 = f97507 + 37;
                f97508 = i3 % 128;
                if (i3 % 2 != 0) {
                    C13059ci.m92025(activity, list2);
                    throw null;
                }
                if (C13059ci.m92025(activity, list2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(m92100(new int[]{649614371, -1637035891, 1372116104, 1750608453, 1392328027, 998879015, -1507570901, 322985766, -846345517, -1027889941}, Color.alpha(0) + 17).intern());
                    sb.append(str);
                    final String string = sb.toString();
                    C13059ci.m92044(C13059ci.this, string, true, false, Collections.singletonList(activity));
                    C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.2.3
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            C13059ci.m92044(C13059ci.this, string, false, false, Collections.singletonList(activity));
                        }
                    });
                    f97508 = (f97507 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13253jn
            /* JADX INFO: renamed from: ﻐ */
            public final void mo90868(Activity activity) {
                int i3 = f97507 + BuildConfig.API_LEVEL;
                f97508 = i3 % 128;
                int[] iArr = {1249395884, 1783370556, 955085687, 265156185, 2113251896, -1132677812, 811613446, -203668684};
                m92101((i3 % 2 != 0 ? m92100(iArr, 107 >> TextUtils.lastIndexOf("", 'z', 0)) : m92100(iArr, TextUtils.lastIndexOf("", '0', 0) + 16)).intern(), activity, list);
                int i4 = f97507 + 55;
                f97508 = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 17 / 0;
                }
            }

            @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13253jn
            /* JADX INFO: renamed from: ｋ */
            public final void mo90869(Activity activity) {
                f97507 = (f97508 + 7) % 128;
                m92101(m92100(new int[]{1249395884, 1783370556, -978779605, 1885827427, 361484004, -829444556}, 11 - TextUtils.getOffsetAfter("", 0)).intern(), activity, list);
                f97507 = (f97508 + 7) % 128;
            }
        };
        f97461 = (f97458 + 17) % 128;
        return interfaceC13253jn;
    }

    /* JADX INFO: renamed from: ﾒ */
    private C13281w m92040(final C13281w c13281w, final C13281w c13281w2) {
        f97461 = (f97458 + 57) % 128;
        if (c13281w == null) {
            c13281w = new C13281w();
        }
        if (c13281w2 == null) {
            c13281w2 = new C13281w();
            f97458 = (f97461 + 91) % 128;
        }
        return new C13281w() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻐ */
            public final void mo92068(JSONObject jSONObject, WebView webView, View view) {
                c13281w2.mo92068(jSONObject, webView, view);
                C13278t.m93387(new c.AnonymousClass4(c13281w, jSONObject, webView, view));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻐ */
            public final void mo92077(JSONObject jSONObject, WebView webView, Object obj, View view) {
                c13281w2.mo92077(jSONObject, webView, obj, view);
                C13278t.m93387(new b.AnonymousClass1(c13281w, jSONObject, webView, obj, view));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻐ */
            public final /* synthetic */ void mo90781(JSONObject jSONObject, WebView webView, View view) {
                mo90781(jSONObject, webView, view);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92071(JSONObject jSONObject, WebView webView, View view) {
                c13281w2.mo92071(jSONObject, webView, view);
                C13278t.m93387(new j.AnonymousClass1(c13281w, jSONObject, webView, view));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﻛ */
            public final void mo92072(JSONObject jSONObject, WebView webView, Object obj, View view) {
                c13281w2.mo92072(jSONObject, webView, obj, view);
                C13278t.m93387(new a.AnonymousClass2(c13281w, jSONObject, webView, obj, view));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92068(JSONObject jSONObject, WebView webView, View view) {
                mo92068(jSONObject, webView, view);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﻛ */
            public final /* synthetic */ void mo92069(JSONObject jSONObject, WebView webView, Object obj, View view) {
                mo92069(jSONObject, webView, obj, view);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ｋ */
            public final void mo90781(JSONObject jSONObject, WebView webView, View view) {
                c13281w2.mo90781(jSONObject, webView, view);
                C13278t.m93387(new e.AnonymousClass3(c13281w, jSONObject, webView, view));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92071(JSONObject jSONObject, WebView webView, View view) {
                mo92071(jSONObject, webView, view);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ｋ */
            public final /* synthetic */ void mo92072(JSONObject jSONObject, WebView webView, Object obj, View view) {
                mo92072(jSONObject, webView, obj, view);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﾇ */
            public final void mo90789(JSONObject jSONObject, WebView webView, View view) {
                c13281w2.mo90789(jSONObject, webView, view);
                C13278t.m93387(new d.AnonymousClass3(c13281w, jSONObject, webView, view));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﾇ */
            public final void mo92069(JSONObject jSONObject, WebView webView, Object obj, View view) {
                c13281w2.mo92069(jSONObject, webView, obj, view);
                C13278t.m93387(new h.AnonymousClass3(c13281w, jSONObject, webView, obj, view));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ void mo92075(JSONObject jSONObject, WebView webView, View view) {
                mo92075(jSONObject, webView, view);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.json.adqualitysdk.sdk.p209i.C13281w
            /* JADX INFO: renamed from: ﾒ */
            public final void mo92075(JSONObject jSONObject, WebView webView, View view) {
                c13281w2.mo92075(jSONObject, webView, view);
                C13278t.m93387(new f.AnonymousClass1(c13281w, jSONObject, webView, view));
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo90789(JSONObject jSONObject, WebView webView, View view) {
                mo90789(jSONObject, webView, view);
            }

            @Override // com.json.adqualitysdk.sdk.p209i.C13281w, com.json.adqualitysdk.sdk.p209i.InterfaceC13275q
            /* JADX INFO: renamed from: ﾒ */
            public final /* synthetic */ void mo92077(JSONObject jSONObject, WebView webView, Object obj, View view) {
                mo92077(jSONObject, webView, obj, view);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX INFO: renamed from: ﾒ */
    private static String m92041(String str, JSONObject jSONObject) {
        byte b3;
        int iHashCode = str.hashCode();
        if (iHashCode != -1655966961) {
            if (iHashCode != -787751952) {
                if (iHashCode == 3619493 && str.equals(m92012(4 - ExpandableListView.getPackedPositionGroup(0L), (byte) (96 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "\u0014\u000e\u0004\r").intern())) {
                    f97458 = (f97461 + 57) % 128;
                    b3 = 1;
                } else {
                    b3 = -1;
                }
            } else if (str.equals(m92042("\u0001\u0000\u0001\u0000\u0001\u0000", false, new int[]{55, 6, 0, 0}).intern())) {
                f97458 = (f97461 + 57) % 128;
                b3 = 2;
            } else {
                b3 = -1;
            }
        } else if (str.equals(m92012(9 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 20), "\r\u000e\u0002\n\u0014\u000e\u0003\u0010").intern())) {
            b3 = 0;
        } else {
            b3 = -1;
        }
        if (b3 == 0) {
            return jSONObject.optString(m92042("\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001", true, new int[]{InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, 14, 70, 0}).intern(), null);
        }
        if (b3 == 1) {
            return jSONObject.optString(m92042("\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000", true, new int[]{123, 15, BuildConfig.API_LEVEL, 13}).intern(), null);
        }
        if (b3 != 2) {
            return null;
        }
        String strOptString = jSONObject.optString(m92012(Process.getGidForName("") + 14, (byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u0014\u000e\u0004\r\u0016\u0013\u000f\u0006\n\u0015\u000e\u0000e").intern(), null);
        f97458 = (f97461 + 87) % 128;
        return strOptString;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92042(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f97460, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ JSONObject m92043(C13059ci c13059ci, Activity activity, Bundle bundle) {
        f97458 = (f97461 + 3) % 128;
        JSONObject jSONObjectM92014 = c13059ci.m92014(activity, bundle);
        int i3 = f97461 + 75;
        f97458 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 23 / 0;
        }
        return jSONObjectM92014;
    }

    /* JADX INFO: renamed from: ﾒ */
    static /* synthetic */ void m92044(C13059ci c13059ci, String str, boolean z2, boolean z3, List list) {
        f97461 = (f97458 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        c13059ci.m92046(str, z2, z3, (List<Object>) list);
        int i3 = f97458 + 59;
        f97461 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x002e  */
    /* JADX INFO: renamed from: ﾒ */
    private void m92045(C13084dg c13084dg) {
        byte b3;
        int i3 = f97458 + 45;
        f97461 = i3 % 128;
        if (i3 % 2 == 0) {
            c13084dg.m92390().hashCode();
            throw null;
        }
        String strM92390 = c13084dg.m92390();
        switch (strM92390.hashCode()) {
            case -1825565413:
                if (!strM92390.equals(m92012(17 - TextUtils.getOffsetAfter("", 0), (byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 104), "\r\u000e\u0002\n\u0014\u000e\u0003\u0010\b\t\r\u0005\u000e\u0010\f\u0013Í").intern())) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1655966961:
                if (!strM92390.equals(m92012(8 - TextUtils.getTrimmedLength(""), (byte) (TextUtils.lastIndexOf("", '0', 0) + 21), "\r\u000e\u0002\n\u0014\u000e\u0003\u0010").intern())) {
                    b3 = -1;
                } else {
                    f97458 = (f97461 + 119) % 128;
                    b3 = 0;
                }
                break;
            case -787751952:
                if (!strM92390.equals(m92042("\u0001\u0000\u0001\u0000\u0001\u0000", false, new int[]{55, 6, 0, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 3619493:
                if (!strM92390.equals(m92012((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 3, (byte) (96 - (Process.myPid() >> 22)), "\u0014\u000e\u0004\r").intern())) {
                    b3 = -1;
                } else {
                    f97458 = (f97461 + 41) % 128;
                    b3 = 1;
                }
                break;
            case 1144592183:
                if (!strM92390.equals(m92042("\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001", true, new int[]{61, 8, 91, 0}).intern())) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        if (b3 == 0) {
            m92030(c13084dg);
            m92017(m92012(8 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (byte) (20 - (ViewConfiguration.getScrollBarSize() >> 8)), "\r\u000e\u0002\n\u0014\u000e\u0003\u0010").intern(), c13084dg);
            return;
        }
        if (b3 == 1) {
            m92023(c13084dg);
            m92017(m92012(4 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 96), "\u0014\u000e\u0004\r").intern(), c13084dg);
            return;
        }
        if (b3 == 2) {
            m92015(c13084dg);
            m92017(m92042("\u0001\u0000\u0001\u0000\u0001\u0000", false, new int[]{55, 6, 0, 0}).intern(), c13084dg);
        } else if (b3 != 3) {
            if (b3 != 4) {
                return;
            }
            this.f97466 = new C13248ji(m92039(m92013(c13084dg.m92387())));
        } else if (this.f97463 == null) {
            this.f97463 = m92026(m92013(c13084dg.m92387()));
            AbstractC13240ja.m93009().m93014(this.f97463);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92046(String str, boolean z2, boolean z3, List<Object> list) {
        f97461 = (f97458 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) % 128;
        try {
            C13088dk c13088dkM92706 = this.f97471.m92706(str);
            if (c13088dkM92706 != null) {
                int i3 = f97461 + 101;
                f97458 = i3 % 128;
                if (i3 % 2 != 0) {
                    this.f97471.m92704(c13088dkM92706.m92434());
                    throw null;
                }
                C13093dp c13093dpM92704 = this.f97471.m92704(c13088dkM92706.m92434());
                if (c13093dpM92704 == null) {
                    String strM92050 = m92050();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m92042("\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{69, 22, 0, 7}).intern());
                    sb.append(c13088dkM92706.m92434());
                    sb.append(m92012((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 10, (byte) (79 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), "\u0016\u0007\u0004\u0005\u0017\r\u0002\u0015\u000b\u0007").intern());
                    C13066cp.m92184(strM92050, sb.toString(), null);
                    return;
                }
                if (z2 == c13088dkM92706.m92432()) {
                    int i4 = f97458 + 53;
                    f97461 = i4 % 128;
                    if (i4 % 2 == 0) {
                        boolean zM92433 = c13088dkM92706.m92433();
                        int i5 = 56 / 0;
                        if (z3 != zM92433) {
                            return;
                        }
                    } else if (z3 != c13088dkM92706.m92433()) {
                        return;
                    }
                    if (C13276r.m93362().m93369()) {
                        C13066cp.m92183(m92050(), str);
                    }
                    c13093dpM92704.m92502(this.f97472, this, list);
                }
            }
        } catch (Throwable th) {
            String strM92051 = m92050();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m92042("\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000", false, new int[]{244, 21, 0, 11}).intern());
            sb2.append(str);
            C13066cp.m92184(strM92051, sb2.toString(), th);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private void m92047(JSONObject jSONObject, C13272n c13272n, C13272n c13272n2, InterfaceC13228ip interfaceC13228ip) {
        f97458 = (f97461 + 77) % 128;
        this.f97465.m93404(jSONObject, m92022(c13272n, c13272n2), m92006(), interfaceC13228ip);
        int i3 = f97461 + 41;
        f97458 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﭴ */
    protected final void m92048() {
        m92005();
        m92010();
        m92009();
        if (this.f97463 != null) {
            int i3 = f97458 + 53;
            f97461 = i3 % 128;
            if (i3 % 2 == 0) {
                AbstractC13240ja.m93009().m93012(this.f97463);
                this.f97463 = null;
                throw null;
            }
            AbstractC13240ja.m93009().m93012(this.f97463);
            this.f97463 = null;
        }
        C13248ji c13248ji = this.f97466;
        if (c13248ji != null) {
            f97458 = (f97461 + 39) % 128;
            c13248ji.m93100();
            this.f97466 = null;
        }
        this.f97470 = null;
    }

    /* JADX INFO: renamed from: ﮐ */
    public final C13094dq m92049() {
        int i3 = f97458;
        C13094dq c13094dq = this.f97472;
        int i4 = i3 + 99;
        f97461 = i4 % 128;
        if (i4 % 2 != 0) {
            return c13094dq;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final String m92050() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92054().m92141());
        sb.append(m92042("\u0001", false, new int[]{27, 1, 0, 0}).intern());
        sb.append(m92060().m92708());
        String string = sb.toString();
        int i3 = f97461 + 117;
        f97458 = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final JSONObject m92051() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C13223ik.f98634, m92054().m92143());
            jSONObject.put(C13223ik.f98589, m92054().m92134());
            jSONObject.put(C13223ik.f98592, m92054().m92139());
        } catch (JSONException e3) {
            String strIntern = m92012((ViewConfiguration.getFadingEdgeLength() >> 16) + 16, (byte) (KeyEvent.getDeadChar(0, 0) + 98), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\b\t\n\u0003\u0004\u0007\u0005\u0007").intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m92042("\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000", false, new int[]{28, 27, 45, 0}).intern());
            sb.append(e3.getLocalizedMessage());
            C13270l.m93301(strIntern, sb.toString());
        }
        f97461 = (f97458 + 85) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final InterfaceC13058ch m92052() {
        int i3 = f97461;
        InterfaceC13058ch interfaceC13058ch = this.f97470;
        int i4 = i3 + 23;
        f97458 = i4 % 128;
        if (i4 % 2 == 0) {
            return interfaceC13058ch;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final C13075cy m92053() {
        int i3 = (f97461 + 101) % 128;
        f97458 = i3;
        C13075cy c13075cy = this.f97468;
        int i4 = i3 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS;
        f97461 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return c13075cy;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final C13062cl m92054() {
        int i3 = f97458;
        int i4 = i3 + 121;
        f97461 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        C13062cl c13062cl = this.f97467;
        int i5 = i3 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR;
        f97461 = i5 % 128;
        if (i5 % 2 != 0) {
            return c13062cl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m92055(InterfaceC13221ii interfaceC13221ii) {
        f97461 = (f97458 + 113) % 128;
        this.f97467.m92132().m91174(interfaceC13221ii);
        f97458 = (f97461 + 117) % 128;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m92056(JSONObject jSONObject) {
        int i3 = f97458 + 77;
        f97461 = i3 % 128;
        int i4 = i3 % 2;
        this.f97464 = C13263jx.m93200(jSONObject, true);
        f97458 = (f97461 + 7) % 128;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final AbstractC13025bb m92057() {
        int i3 = f97458;
        int i4 = i3 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f97461 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        AbstractC13025bb abstractC13025bb = this.f97469;
        int i5 = i3 + 25;
        f97461 = i5 % 128;
        if (i5 % 2 != 0) {
            return abstractC13025bb;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final C13093dp m92058(String str) {
        int i3 = (f97461 + 41) % 128;
        f97458 = i3;
        if (str != null) {
            return m92060().m92704(str);
        }
        f97461 = (i3 + 49) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m92059(String str, JSONObject jSONObject) {
        if (str.equals(m92042("\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001", false, new int[]{265, 12, 18, 8}).intern())) {
            int i3 = f97461 + 65;
            f97458 = i3 % 128;
            if (i3 % 2 != 0) {
                this.f97467.m92132().m91180(jSONObject);
                int i4 = 39 / 0;
            } else {
                this.f97467.m92132().m91180(jSONObject);
            }
        } else if (!(!str.equals(m92012(9 - View.resolveSize(0, 0), (byte) (98 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0012\f\u0019\u0010\u0015\u0000\u0007\u0003Æ").intern()))) {
            this.f97467.m92132().m91176(jSONObject);
        }
        JSONObject jSONObjectM93199 = C13263jx.m93199(m92035(jSONObject));
        if (str.equals(C13223ik.f98597)) {
            int i5 = f97458 + 107;
            f97461 = i5 % 128;
            if (i5 % 2 != 0) {
                this.f97467.m92132().m91183(jSONObjectM93199);
                return;
            } else {
                this.f97467.m92132().m91183(jSONObjectM93199);
                throw null;
            }
        }
        if (str.equals(C13223ik.f98595)) {
            this.f97467.m92132().m91179(jSONObjectM93199);
            return;
        }
        if (str.equals(C13223ik.f98601)) {
            this.f97467.m92132().m91178(jSONObjectM93199);
            return;
        }
        if (str.equals(C13223ik.f98599)) {
            this.f97467.m92132().m91172(jSONObjectM93199);
            return;
        }
        if (str.equals(C13223ik.f98594)) {
            this.f97467.m92132().m91170(jSONObjectM93199);
            return;
        }
        if (str.equals(C13223ik.f98596)) {
            this.f97467.m92132().m91171(jSONObjectM93199);
        } else if (str.equals(C13223ik.f98598)) {
            this.f97467.m92132().m91173(jSONObjectM93199);
        } else {
            this.f97467.m92132().m91182(str, jSONObject);
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final C13198hm m92060() {
        C13198hm c13198hm;
        int i3 = f97461 + 21;
        int i4 = i3 % 128;
        f97458 = i4;
        if (i3 % 2 != 0) {
            c13198hm = this.f97471;
            int i5 = 42 / 0;
        } else {
            c13198hm = this.f97471;
        }
        f97461 = (i4 + 83) % 128;
        return c13198hm;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final JSONObject m92061() {
        int i3 = (f97461 + 113) % 128;
        f97458 = i3;
        JSONObject jSONObject = this.f97464;
        f97461 = (i3 + 81) % 128;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final Context m92062() {
        f97461 = (f97458 + 9) % 128;
        Context contextM92130 = m92054().m92130();
        f97461 = (f97458 + 73) % 128;
        return contextM92130;
    }

    /* JADX INFO: renamed from: ﾒ */
    protected final void m92063(String str, List<Object> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(m92042("\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000", true, new int[]{228, 16, 96, 8}).intern());
        sb.append(str);
        m92031(sb.toString(), list);
        int i3 = f97458 + BuildConfig.API_LEVEL;
        f97461 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }
}
