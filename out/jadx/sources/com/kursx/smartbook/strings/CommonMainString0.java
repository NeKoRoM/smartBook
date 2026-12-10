package com.kursx.smartbook.strings;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.compose.resources.StringResource;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b®\u0001\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\f\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001b\u0010\u000f\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001b\u0010\u0012\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001b\u0010\u0015\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001b\u0010\u0018\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001b\u0010\u001b\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001b\u0010\u001e\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001b\u0010!\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u001b\u0010$\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u001b\u0010'\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u001b\u0010*\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u001b\u0010-\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u001b\u00100\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\bR\u001b\u00103\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u001b\u00106\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u001b\u00109\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u001b\u0010<\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u001b\u0010?\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u001b\u0010B\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u001b\u0010E\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u001b\u0010H\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bG\u0010\bR\u001b\u0010K\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\bR\u001b\u0010N\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u0006\u001a\u0004\bM\u0010\bR\u001b\u0010Q\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u001b\u0010T\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\bS\u0010\bR\u001b\u0010W\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\bR\u001b\u0010Z\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\u0006\u001a\u0004\bY\u0010\bR\u001b\u0010]\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b\\\u0010\bR\u001b\u0010`\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b_\u0010\bR\u001b\u0010c\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u001b\u0010f\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\be\u0010\bR\u001b\u0010i\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bh\u0010\bR\u001b\u0010l\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bk\u0010\bR\u001b\u0010o\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bn\u0010\bR\u001b\u0010r\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010\u0006\u001a\u0004\bq\u0010\bR\u001b\u0010u\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bt\u0010\bR\u001b\u0010x\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bv\u0010\u0006\u001a\u0004\bw\u0010\bR\u001b\u0010{\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\bz\u0010\bR\u001b\u0010~\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b|\u0010\u0006\u001a\u0004\b}\u0010\bR\u001d\u0010\u0081\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\r\n\u0004\b\u007f\u0010\u0006\u001a\u0005\b\u0080\u0001\u0010\bR\u001e\u0010\u0084\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010\u0006\u001a\u0005\b\u0083\u0001\u0010\bR\u001e\u0010\u0087\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010\u0006\u001a\u0005\b\u0086\u0001\u0010\bR\u001e\u0010\u008a\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010\u0006\u001a\u0005\b\u0089\u0001\u0010\bR\u001e\u0010\u008d\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010\u0006\u001a\u0005\b\u008c\u0001\u0010\bR\u001e\u0010\u0090\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010\u0006\u001a\u0005\b\u008f\u0001\u0010\bR\u001e\u0010\u0093\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010\u0006\u001a\u0005\b\u0092\u0001\u0010\bR\u001e\u0010\u0096\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010\u0006\u001a\u0005\b\u0095\u0001\u0010\bR\u001e\u0010\u0099\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u0006\u001a\u0005\b\u0098\u0001\u0010\bR\u001e\u0010\u009c\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\u0006\u001a\u0005\b\u009b\u0001\u0010\bR\u001e\u0010\u009f\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010\u0006\u001a\u0005\b\u009e\u0001\u0010\bR\u001e\u0010¢\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b \u0001\u0010\u0006\u001a\u0005\b¡\u0001\u0010\bR\u001e\u0010¥\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b£\u0001\u0010\u0006\u001a\u0005\b¤\u0001\u0010\bR\u001e\u0010¨\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¦\u0001\u0010\u0006\u001a\u0005\b§\u0001\u0010\bR\u001e\u0010«\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b©\u0001\u0010\u0006\u001a\u0005\bª\u0001\u0010\bR\u001e\u0010®\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¬\u0001\u0010\u0006\u001a\u0005\b\u00ad\u0001\u0010\bR\u001e\u0010±\u0001\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b¯\u0001\u0010\u0006\u001a\u0005\b°\u0001\u0010\b¨\u0006²\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/strings/CommonMainString0;", "", "<init>", "()V", "Lorg/jetbrains/compose/resources/StringResource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "F0", "()Lorg/jetbrains/compose/resources/StringResource;", "about", "c", "G0", "activate_day_subscription", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "H0", "add", "e", "I0", "add_language", "f", "J0", "ai", "g", "K0", "alternative_translations", "h", "L0", "application_not_found", "i", "M0", "back", "j", "N0", "cancel", CampaignEx.JSON_KEY_AD_K, "O0", "choose_a_book", "l", "P0", "choose_program", "m", "Q0", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, C13832nb.f102296q, "R0", "compare", "o", "S0", "compare_translators", TtmlNode.TAG_P, "T0", "continue_", CampaignEx.JSON_KEY_AD_Q, "U0", "dayly_trial_description", "r", "V0", "dayly_trial_description_1", "s", "W0", "dayly_trial_description_2", "t", "X0", "dayly_trial_description_3", "u", "Y0", "days_free_trial", "v", "Z0", "export", "w", "a1", "faq_automatic_translation", "x", "b1", "faq_pronunciation", "y", "c1", "first_day_offer", "z", "d1", "first_month_off", "A", "e1", "for_free", "B", "f1", "go", "C", "g1", "highlight_in_text", "D", "h1", "import_txt", "E", "i1", "know_how_improve_app", "F", "j1", "lang_interface", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "k1", "language", "H", "l1", "learnt_words", "I", "m1", "more_details", "J", "n1", "next_translator_warning", "K", "o1", "onboarding_warning", "L", "p1", "page_by_page", "M", "q1", "privacy_policy", "N", "r1", "rate_app", "O", "s1", "reading_mode_selection", "P", "t1", "save", "Q", "u1", "select_native_language", "R", "v1", "show_more", "S", "w1", "skip", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "x1", "start", "U", "y1", "store", "V", "z1", "subscription_acivated", "W", "A1", "suggest_improvement", "X", "B1", "text", "Y", "C1", "translation_not_found", "Z", "D1", "turn_off_ads_day", "a0", "E1", "turn_off_ads_hour", "b0", "F1", "update_application", "c0", "G1", "vertical", "d0", "H1", "visit_feedback", "e0", "I1", "what_book_language", "f0", "J1", "write_to_support", "strings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class CommonMainString0 {

    /* JADX INFO: renamed from: a */
    public static final CommonMainString0 f119543a = new CommonMainString0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Lazy about = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109702f0();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Lazy activate_day_subscription = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109705g0();
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Lazy add = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109708h0();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Lazy add_language = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.g0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109711i0();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final Lazy ai = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.s0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109714j0();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final Lazy alternative_translations = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.b1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109717k0();
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final Lazy application_not_found = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.c1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109720l0();
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final Lazy back = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.d1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109723m0();
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final Lazy cancel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.e1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109726n0();
        }
    });

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final Lazy choose_a_book = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.f1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109729o0();
        }
    });

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final Lazy choose_program = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.q
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109732p0();
        }
    });

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final Lazy close = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.c0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109734q0();
        }
    });

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final Lazy compare = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.n0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109736r0();
        }
    });

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final Lazy compare_translators = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.y0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109738s0();
        }
    });

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final Lazy continue_ = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.g1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109740t0();
        }
    });

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final Lazy dayly_trial_description = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.h1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109748x0();
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final Lazy dayly_trial_description_1 = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.i1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109742u0();
        }
    });

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final Lazy dayly_trial_description_2 = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.j1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109744v0();
        }
    });

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final Lazy dayly_trial_description_3 = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.k1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109746w0();
        }
    });

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final Lazy days_free_trial = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109750y0();
        }
    });

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final Lazy export = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109752z0();
        }
    });

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final Lazy faq_automatic_translation = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109640A0();
        }
    });

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final Lazy faq_pronunciation = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109642B0();
        }
    });

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final Lazy first_day_offer = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109644C0();
        }
    });

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final Lazy first_month_off = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109646D0();
        }
    });

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final Lazy for_free = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109648E0();
        }
    });

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final Lazy go = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109655K1();
        }
    });

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final Lazy highlight_in_text = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109657L1();
        }
    });

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final Lazy import_txt = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.s
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109659M1();
        }
    });

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final Lazy know_how_improve_app = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109661N1();
        }
    });

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final Lazy lang_interface = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.v
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109663O1();
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final Lazy language = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109665P1();
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final Lazy learnt_words = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.x
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109667Q1();
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final Lazy more_details = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109669R1();
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final Lazy next_translator_warning = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.z
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109671S1();
        }
    });

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final Lazy onboarding_warning = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.a0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109673T1();
        }
    });

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final Lazy page_by_page = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.b0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109675U1();
        }
    });

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final Lazy privacy_policy = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.d0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109677V1();
        }
    });

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final Lazy rate_app = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.e0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109679W1();
        }
    });

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final Lazy reading_mode_selection = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.f0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109681X1();
        }
    });

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final Lazy save = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.h0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109683Y1();
        }
    });

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final Lazy select_native_language = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.i0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109685Z1();
        }
    });

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final Lazy show_more = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.j0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109688a2();
        }
    });

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final Lazy skip = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.k0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109691b2();
        }
    });

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final Lazy start = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.l0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109694c2();
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final Lazy store = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.m0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109697d2();
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final Lazy subscription_acivated = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.o0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109700e2();
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final Lazy suggest_improvement = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.p0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109703f2();
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final Lazy text = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.q0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109706g2();
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final Lazy translation_not_found = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.r0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109709h2();
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final Lazy turn_off_ads_day = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.t0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109712i2();
        }
    });

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private static final Lazy turn_off_ads_hour = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.u0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109715j2();
        }
    });

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private static final Lazy update_application = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.v0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109718k2();
        }
    });

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private static final Lazy vertical = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.w0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109721l2();
        }
    });

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private static final Lazy visit_feedback = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.x0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109724m2();
        }
    });

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private static final Lazy what_book_language = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.z0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109727n2();
        }
    });

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private static final Lazy write_to_support = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.strings.a1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CommonMainString0.m109730o2();
        }
    });

    private CommonMainString0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final StringResource m109640A0() {
        return String0_commonMainKt.m109830G1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final StringResource m109642B0() {
        return String0_commonMainKt.m109833H1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final StringResource m109644C0() {
        return String0_commonMainKt.m109836I1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final StringResource m109646D0() {
        return String0_commonMainKt.m109839J1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final StringResource m109648E0() {
        return String0_commonMainKt.m109842K1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static final StringResource m109655K1() {
        return String0_commonMainKt.m109845L1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L1 */
    public static final StringResource m109657L1() {
        return String0_commonMainKt.m109848M1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M1 */
    public static final StringResource m109659M1() {
        return String0_commonMainKt.m109851N1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1 */
    public static final StringResource m109661N1() {
        return String0_commonMainKt.m109854O1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O1 */
    public static final StringResource m109663O1() {
        return String0_commonMainKt.m109857P1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public static final StringResource m109665P1() {
        return String0_commonMainKt.m109860Q1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1 */
    public static final StringResource m109667Q1() {
        return String0_commonMainKt.m109863R1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R1 */
    public static final StringResource m109669R1() {
        return String0_commonMainKt.m109866S1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S1 */
    public static final StringResource m109671S1() {
        return String0_commonMainKt.m109869T1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T1 */
    public static final StringResource m109673T1() {
        return String0_commonMainKt.m109872U1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U1 */
    public static final StringResource m109675U1() {
        return String0_commonMainKt.m109875V1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V1 */
    public static final StringResource m109677V1() {
        return String0_commonMainKt.m109878W1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W1 */
    public static final StringResource m109679W1() {
        return String0_commonMainKt.m109881X1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X1 */
    public static final StringResource m109681X1() {
        return String0_commonMainKt.m109884Y1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y1 */
    public static final StringResource m109683Y1() {
        return String0_commonMainKt.m109887Z1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z1 */
    public static final StringResource m109685Z1() {
        return String0_commonMainKt.m109891a2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a2 */
    public static final StringResource m109688a2() {
        return String0_commonMainKt.m109895b2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b2 */
    public static final StringResource m109691b2() {
        return String0_commonMainKt.m109899c2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c2 */
    public static final StringResource m109694c2() {
        return String0_commonMainKt.m109903d2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d2 */
    public static final StringResource m109697d2() {
        return String0_commonMainKt.m109907e2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e2 */
    public static final StringResource m109700e2() {
        return String0_commonMainKt.m109911f2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final StringResource m109702f0() {
        return String0_commonMainKt.m109934l1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f2 */
    public static final StringResource m109703f2() {
        return String0_commonMainKt.m109915g2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final StringResource m109705g0() {
        return String0_commonMainKt.m109938m1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g2 */
    public static final StringResource m109706g2() {
        return String0_commonMainKt.m109919h2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final StringResource m109708h0() {
        return String0_commonMainKt.m109942n1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h2 */
    public static final StringResource m109709h2() {
        return String0_commonMainKt.m109923i2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final StringResource m109711i0() {
        return String0_commonMainKt.m109946o1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i2 */
    public static final StringResource m109712i2() {
        return String0_commonMainKt.m109927j2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final StringResource m109714j0() {
        return String0_commonMainKt.m109950p1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j2 */
    public static final StringResource m109715j2() {
        return String0_commonMainKt.m109931k2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final StringResource m109717k0() {
        return String0_commonMainKt.m109954q1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k2 */
    public static final StringResource m109718k2() {
        return String0_commonMainKt.m109935l2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final StringResource m109720l0() {
        return String0_commonMainKt.m109957r1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l2 */
    public static final StringResource m109721l2() {
        return String0_commonMainKt.m109939m2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final StringResource m109723m0() {
        return String0_commonMainKt.m109960s1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m2 */
    public static final StringResource m109724m2() {
        return String0_commonMainKt.m109943n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final StringResource m109726n0() {
        return String0_commonMainKt.m109963t1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n2 */
    public static final StringResource m109727n2() {
        return String0_commonMainKt.m109947o2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final StringResource m109729o0() {
        return String0_commonMainKt.m109966u1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o2 */
    public static final StringResource m109730o2() {
        return String0_commonMainKt.m109951p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final StringResource m109732p0() {
        return String0_commonMainKt.m109969v1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final StringResource m109734q0() {
        return String0_commonMainKt.m109972w1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final StringResource m109736r0() {
        return String0_commonMainKt.m109975x1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final StringResource m109738s0() {
        return String0_commonMainKt.m109978y1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final StringResource m109740t0() {
        return String0_commonMainKt.m109981z1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final StringResource m109742u0() {
        return String0_commonMainKt.m109815B1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final StringResource m109744v0() {
        return String0_commonMainKt.m109818C1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final StringResource m109746w0() {
        return String0_commonMainKt.m109821D1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final StringResource m109748x0() {
        return String0_commonMainKt.m109812A1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static final StringResource m109750y0() {
        return String0_commonMainKt.m109824E1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final StringResource m109752z0() {
        return String0_commonMainKt.m109827F1();
    }

    /* JADX INFO: renamed from: A1 */
    public final StringResource m109753A1() {
        return (StringResource) suggest_improvement.getValue();
    }

    /* JADX INFO: renamed from: B1 */
    public final StringResource m109754B1() {
        return (StringResource) text.getValue();
    }

    /* JADX INFO: renamed from: C1 */
    public final StringResource m109755C1() {
        return (StringResource) translation_not_found.getValue();
    }

    /* JADX INFO: renamed from: D1 */
    public final StringResource m109756D1() {
        return (StringResource) turn_off_ads_day.getValue();
    }

    /* JADX INFO: renamed from: E1 */
    public final StringResource m109757E1() {
        return (StringResource) turn_off_ads_hour.getValue();
    }

    /* JADX INFO: renamed from: F0 */
    public final StringResource m109758F0() {
        return (StringResource) about.getValue();
    }

    /* JADX INFO: renamed from: F1 */
    public final StringResource m109759F1() {
        return (StringResource) update_application.getValue();
    }

    /* JADX INFO: renamed from: G0 */
    public final StringResource m109760G0() {
        return (StringResource) activate_day_subscription.getValue();
    }

    /* JADX INFO: renamed from: G1 */
    public final StringResource m109761G1() {
        return (StringResource) vertical.getValue();
    }

    /* JADX INFO: renamed from: H0 */
    public final StringResource m109762H0() {
        return (StringResource) add.getValue();
    }

    /* JADX INFO: renamed from: H1 */
    public final StringResource m109763H1() {
        return (StringResource) visit_feedback.getValue();
    }

    /* JADX INFO: renamed from: I0 */
    public final StringResource m109764I0() {
        return (StringResource) add_language.getValue();
    }

    /* JADX INFO: renamed from: I1 */
    public final StringResource m109765I1() {
        return (StringResource) what_book_language.getValue();
    }

    /* JADX INFO: renamed from: J0 */
    public final StringResource m109766J0() {
        return (StringResource) ai.getValue();
    }

    /* JADX INFO: renamed from: J1 */
    public final StringResource m109767J1() {
        return (StringResource) write_to_support.getValue();
    }

    /* JADX INFO: renamed from: K0 */
    public final StringResource m109768K0() {
        return (StringResource) alternative_translations.getValue();
    }

    /* JADX INFO: renamed from: L0 */
    public final StringResource m109769L0() {
        return (StringResource) application_not_found.getValue();
    }

    /* JADX INFO: renamed from: M0 */
    public final StringResource m109770M0() {
        return (StringResource) back.getValue();
    }

    /* JADX INFO: renamed from: N0 */
    public final StringResource m109771N0() {
        return (StringResource) cancel.getValue();
    }

    /* JADX INFO: renamed from: O0 */
    public final StringResource m109772O0() {
        return (StringResource) choose_a_book.getValue();
    }

    /* JADX INFO: renamed from: P0 */
    public final StringResource m109773P0() {
        return (StringResource) choose_program.getValue();
    }

    /* JADX INFO: renamed from: Q0 */
    public final StringResource m109774Q0() {
        return (StringResource) close.getValue();
    }

    /* JADX INFO: renamed from: R0 */
    public final StringResource m109775R0() {
        return (StringResource) compare.getValue();
    }

    /* JADX INFO: renamed from: S0 */
    public final StringResource m109776S0() {
        return (StringResource) compare_translators.getValue();
    }

    /* JADX INFO: renamed from: T0 */
    public final StringResource m109777T0() {
        return (StringResource) continue_.getValue();
    }

    /* JADX INFO: renamed from: U0 */
    public final StringResource m109778U0() {
        return (StringResource) dayly_trial_description.getValue();
    }

    /* JADX INFO: renamed from: V0 */
    public final StringResource m109779V0() {
        return (StringResource) dayly_trial_description_1.getValue();
    }

    /* JADX INFO: renamed from: W0 */
    public final StringResource m109780W0() {
        return (StringResource) dayly_trial_description_2.getValue();
    }

    /* JADX INFO: renamed from: X0 */
    public final StringResource m109781X0() {
        return (StringResource) dayly_trial_description_3.getValue();
    }

    /* JADX INFO: renamed from: Y0 */
    public final StringResource m109782Y0() {
        return (StringResource) days_free_trial.getValue();
    }

    /* JADX INFO: renamed from: Z0 */
    public final StringResource m109783Z0() {
        return (StringResource) export.getValue();
    }

    /* JADX INFO: renamed from: a1 */
    public final StringResource m109784a1() {
        return (StringResource) faq_automatic_translation.getValue();
    }

    /* JADX INFO: renamed from: b1 */
    public final StringResource m109785b1() {
        return (StringResource) faq_pronunciation.getValue();
    }

    /* JADX INFO: renamed from: c1 */
    public final StringResource m109786c1() {
        return (StringResource) first_day_offer.getValue();
    }

    /* JADX INFO: renamed from: d1 */
    public final StringResource m109787d1() {
        return (StringResource) first_month_off.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final StringResource m109788e1() {
        return (StringResource) for_free.getValue();
    }

    /* JADX INFO: renamed from: f1 */
    public final StringResource m109789f1() {
        return (StringResource) go.getValue();
    }

    /* JADX INFO: renamed from: g1 */
    public final StringResource m109790g1() {
        return (StringResource) highlight_in_text.getValue();
    }

    /* JADX INFO: renamed from: h1 */
    public final StringResource m109791h1() {
        return (StringResource) import_txt.getValue();
    }

    /* JADX INFO: renamed from: i1 */
    public final StringResource m109792i1() {
        return (StringResource) know_how_improve_app.getValue();
    }

    /* JADX INFO: renamed from: j1 */
    public final StringResource m109793j1() {
        return (StringResource) lang_interface.getValue();
    }

    /* JADX INFO: renamed from: k1 */
    public final StringResource m109794k1() {
        return (StringResource) language.getValue();
    }

    /* JADX INFO: renamed from: l1 */
    public final StringResource m109795l1() {
        return (StringResource) learnt_words.getValue();
    }

    /* JADX INFO: renamed from: m1 */
    public final StringResource m109796m1() {
        return (StringResource) more_details.getValue();
    }

    /* JADX INFO: renamed from: n1 */
    public final StringResource m109797n1() {
        return (StringResource) next_translator_warning.getValue();
    }

    /* JADX INFO: renamed from: o1 */
    public final StringResource m109798o1() {
        return (StringResource) onboarding_warning.getValue();
    }

    /* JADX INFO: renamed from: p1 */
    public final StringResource m109799p1() {
        return (StringResource) page_by_page.getValue();
    }

    /* JADX INFO: renamed from: q1 */
    public final StringResource m109800q1() {
        return (StringResource) privacy_policy.getValue();
    }

    /* JADX INFO: renamed from: r1 */
    public final StringResource m109801r1() {
        return (StringResource) rate_app.getValue();
    }

    /* JADX INFO: renamed from: s1 */
    public final StringResource m109802s1() {
        return (StringResource) reading_mode_selection.getValue();
    }

    /* JADX INFO: renamed from: t1 */
    public final StringResource m109803t1() {
        return (StringResource) save.getValue();
    }

    /* JADX INFO: renamed from: u1 */
    public final StringResource m109804u1() {
        return (StringResource) select_native_language.getValue();
    }

    /* JADX INFO: renamed from: v1 */
    public final StringResource m109805v1() {
        return (StringResource) show_more.getValue();
    }

    /* JADX INFO: renamed from: w1 */
    public final StringResource m109806w1() {
        return (StringResource) skip.getValue();
    }

    /* JADX INFO: renamed from: x1 */
    public final StringResource m109807x1() {
        return (StringResource) start.getValue();
    }

    /* JADX INFO: renamed from: y1 */
    public final StringResource m109808y1() {
        return (StringResource) store.getValue();
    }

    /* JADX INFO: renamed from: z1 */
    public final StringResource m109809z1() {
        return (StringResource) subscription_acivated.getValue();
    }
}
