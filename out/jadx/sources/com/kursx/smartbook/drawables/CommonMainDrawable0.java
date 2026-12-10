package com.kursx.smartbook.drawables;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.compose.resources.DrawableResource;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bB\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001b\u0010\u000f\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001b\u0010\u0012\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001b\u0010\u0015\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001b\u0010\u0018\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001b\u0010\u001b\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001b\u0010\u001e\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001b\u0010!\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u001b\u0010$\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u001b\u0010'\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u001b\u0010*\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u001b\u0010-\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u001b\u00100\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\bR\u001b\u00103\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u001b\u00106\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u001b\u00109\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u001b\u0010<\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u001b\u0010?\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u001b\u0010B\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u001b\u0010E\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\b¨\u0006F"}, m150671d2 = {"Lcom/kursx/smartbook/drawables/CommonMainDrawable0;", "", "<init>", "()V", "Lorg/jetbrains/compose/resources/DrawableResource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "w", "()Lorg/jetbrains/compose/resources/DrawableResource;", "bg_feedback_item", "c", "x", "ic_add_word", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "y", "ic_back", "e", "z", "ic_close", "f", "A", "ic_close_dark", "g", "B", "ic_expand", "h", "C", "ic_feedback_example", "i", "D", "ic_gmail", "j", "E", "ic_google_play", CampaignEx.JSON_KEY_AD_K, "F", "ic_horizontal_scroll", "l", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ic_next", "m", "H", "ic_onboarding_language", C13832nb.f102296q, "I", "ic_rate_star", "o", "J", "ic_reading_mode", TtmlNode.TAG_P, "K", "ic_reddit", CampaignEx.JSON_KEY_AD_Q, "L", "ic_search_field", "r", "M", "ic_small_next", "s", "N", "ic_subscription", "t", "O", "ic_telegram", "u", "P", "ic_vertical_scroll", "v", "Q", "ic_x", "drawables_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class CommonMainDrawable0 {

    /* JADX INFO: renamed from: a */
    public static final CommonMainDrawable0 f109030a = new CommonMainDrawable0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Lazy bg_feedback_item = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102506v();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Lazy ic_add_word = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102465R();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Lazy ic_back = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102466S();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Lazy ic_close = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102468U();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final Lazy ic_close_dark = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102467T();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final Lazy ic_expand = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102469V();
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final Lazy ic_feedback_example = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102470W();
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final Lazy ic_gmail = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102471X();
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final Lazy ic_google_play = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102472Y();
        }
    });

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final Lazy ic_horizontal_scroll = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.s
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102473Z();
        }
    });

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final Lazy ic_next = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.q
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102475a0();
        }
    });

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final Lazy ic_onboarding_language = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102477b0();
        }
    });

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final Lazy ic_rate_star = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102479c0();
        }
    });

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final Lazy ic_reading_mode = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.v
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102481d0();
        }
    });

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final Lazy ic_reddit = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102483e0();
        }
    });

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final Lazy ic_search_field = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.x
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102485f0();
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final Lazy ic_small_next = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102487g0();
        }
    });

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final Lazy ic_subscription = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.z
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102489h0();
        }
    });

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final Lazy ic_telegram = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.a0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102491i0();
        }
    });

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final Lazy ic_vertical_scroll = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102493j0();
        }
    });

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final Lazy ic_x = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.drawables.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainDrawable0.m102495k0();
        }
    });

    private CommonMainDrawable0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final DrawableResource m102465R() {
        return Drawable0_commonMainKt.m102546S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final DrawableResource m102466S() {
        return Drawable0_commonMainKt.m102547T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final DrawableResource m102467T() {
        return Drawable0_commonMainKt.m102549V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final DrawableResource m102468U() {
        return Drawable0_commonMainKt.m102548U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final DrawableResource m102469V() {
        return Drawable0_commonMainKt.m102550W();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final DrawableResource m102470W() {
        return Drawable0_commonMainKt.m102551X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final DrawableResource m102471X() {
        return Drawable0_commonMainKt.m102552Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final DrawableResource m102472Y() {
        return Drawable0_commonMainKt.m102553Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final DrawableResource m102473Z() {
        return Drawable0_commonMainKt.m102555a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final DrawableResource m102475a0() {
        return Drawable0_commonMainKt.m102557b0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final DrawableResource m102477b0() {
        return Drawable0_commonMainKt.m102559c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final DrawableResource m102479c0() {
        return Drawable0_commonMainKt.m102561d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final DrawableResource m102481d0() {
        return Drawable0_commonMainKt.m102563e0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final DrawableResource m102483e0() {
        return Drawable0_commonMainKt.m102565f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final DrawableResource m102485f0() {
        return Drawable0_commonMainKt.m102567g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final DrawableResource m102487g0() {
        return Drawable0_commonMainKt.m102569h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final DrawableResource m102489h0() {
        return Drawable0_commonMainKt.m102571i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final DrawableResource m102491i0() {
        return Drawable0_commonMainKt.m102573j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final DrawableResource m102493j0() {
        return Drawable0_commonMainKt.m102575k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final DrawableResource m102495k0() {
        return Drawable0_commonMainKt.m102577l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final DrawableResource m102506v() {
        return Drawable0_commonMainKt.m102545R();
    }

    /* JADX INFO: renamed from: A */
    public final DrawableResource m102507A() {
        return (DrawableResource) ic_close_dark.getValue();
    }

    /* JADX INFO: renamed from: B */
    public final DrawableResource m102508B() {
        return (DrawableResource) ic_expand.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final DrawableResource m102509C() {
        return (DrawableResource) ic_feedback_example.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final DrawableResource m102510D() {
        return (DrawableResource) ic_gmail.getValue();
    }

    /* JADX INFO: renamed from: E */
    public final DrawableResource m102511E() {
        return (DrawableResource) ic_google_play.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final DrawableResource m102512F() {
        return (DrawableResource) ic_horizontal_scroll.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final DrawableResource m102513G() {
        return (DrawableResource) ic_next.getValue();
    }

    /* JADX INFO: renamed from: H */
    public final DrawableResource m102514H() {
        return (DrawableResource) ic_onboarding_language.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final DrawableResource m102515I() {
        return (DrawableResource) ic_rate_star.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final DrawableResource m102516J() {
        return (DrawableResource) ic_reading_mode.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final DrawableResource m102517K() {
        return (DrawableResource) ic_reddit.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final DrawableResource m102518L() {
        return (DrawableResource) ic_search_field.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final DrawableResource m102519M() {
        return (DrawableResource) ic_small_next.getValue();
    }

    /* JADX INFO: renamed from: N */
    public final DrawableResource m102520N() {
        return (DrawableResource) ic_subscription.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final DrawableResource m102521O() {
        return (DrawableResource) ic_telegram.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final DrawableResource m102522P() {
        return (DrawableResource) ic_vertical_scroll.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final DrawableResource m102523Q() {
        return (DrawableResource) ic_x.getValue();
    }

    /* JADX INFO: renamed from: w */
    public final DrawableResource m102524w() {
        return (DrawableResource) bg_feedback_item.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final DrawableResource m102525x() {
        return (DrawableResource) ic_add_word.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final DrawableResource m102526y() {
        return (DrawableResource) ic_back.getValue();
    }

    /* JADX INFO: renamed from: z */
    public final DrawableResource m102527z() {
        return (DrawableResource) ic_close.getValue();
    }
}
