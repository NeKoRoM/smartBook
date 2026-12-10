package com.kursx.smartbook.strings;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a,\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/strings/StringRes;", "id", "Lorg/jetbrains/compose/resources/StringResource;", "c", "(Lcom/kursx/smartbook/strings/StringRes;)Lorg/jetbrains/compose/resources/StringResource;", "", "", "args", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/strings/StringRes;[Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "a", "(Lcom/kursx/smartbook/strings/StringRes;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/strings/StringRes;[Ljava/lang/Object;)Ljava/lang/String;", "strings_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class StringResKt {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f119640a;

        static {
            int[] iArr = new int[StringRes.values().length];
            try {
                iArr[StringRes.highlight_in_text.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StringRes.export.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StringRes.save.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StringRes.choose_program.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StringRes.application_not_found.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StringRes.back.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StringRes.import_txt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StringRes.learnt_words.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StringRes.compare.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StringRes.rate_app.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[StringRes.know_how_improve_app.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[StringRes.visit_feedback.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[StringRes.go.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[StringRes.skip.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[StringRes.continue_.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[StringRes.what_book_language.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[StringRes.lang_interface.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[StringRes.add_language.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[StringRes.onboarding_warning.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[StringRes.select_native_language.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[StringRes.reading_mode_selection.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[StringRes.vertical.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[StringRes.page_by_page.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[StringRes.cancel.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[StringRes.language.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[StringRes.text.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[StringRes.add.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[StringRes.choose_a_book.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[StringRes.update_application.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[StringRes.next_translator_warning.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[StringRes.store.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[StringRes.activate_day_subscription.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[StringRes.dayly_trial_description.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[StringRes.dayly_trial_description_1.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[StringRes.dayly_trial_description_2.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[StringRes.dayly_trial_description_3.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[StringRes.close.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[StringRes.subscription_acivated.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[StringRes.show_more.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[StringRes.write_to_support.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[StringRes.suggest_improvement.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[StringRes.privacy_policy.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[StringRes.about.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[StringRes.for_free.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[StringRes.ai.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[StringRes.alternative_translations.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[StringRes.translation_not_found.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[StringRes.compare_translators.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[StringRes.turn_off_ads_hour.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[StringRes.turn_off_ads_day.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[StringRes.faq_automatic_translation.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[StringRes.faq_pronunciation.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[StringRes.first_month_off.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[StringRes.days_free_trial.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[StringRes.first_day_offer.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[StringRes.more_details.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[StringRes.start.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            f119640a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m109983a(StringRes stringRes, Object[] objArr, Continuation continuation) {
        return StringResourcesKt.m163710c(m109985c(stringRes), Arrays.copyOf(objArr, objArr.length), continuation);
    }

    /* JADX INFO: renamed from: b */
    public static final String m109984b(StringRes id, Object... args) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(args, "args");
        return (String) BuildersKt__BuildersKt.m158290b(null, new StringResKt$getStringBlocking$1(id, args, null), 1, null);
    }

    /* JADX INFO: renamed from: c */
    public static final StringResource m109985c(StringRes id) {
        Intrinsics.m151744j(id, "id");
        switch (WhenMappings.f119640a[id.ordinal()]) {
            case 1:
                return String0_commonMainKt.m109832H0(Res.string.f119580a);
            case 2:
                return String0_commonMainKt.m109811A0(Res.string.f119580a);
            case 3:
                return String0_commonMainKt.m109871U0(Res.string.f119580a);
            case 4:
                return String0_commonMainKt.m109953q0(Res.string.f119580a);
            case 5:
                return String0_commonMainKt.m109937m0(Res.string.f119580a);
            case 6:
                return String0_commonMainKt.m109941n0(Res.string.f119580a);
            case 7:
                return String0_commonMainKt.m109835I0(Res.string.f119580a);
            case 8:
                return String0_commonMainKt.m109847M0(Res.string.f119580a);
            case 9:
                return String0_commonMainKt.m109959s0(Res.string.f119580a);
            case 10:
                return String0_commonMainKt.m109865S0(Res.string.f119580a);
            case 11:
                return String0_commonMainKt.m109838J0(Res.string.f119580a);
            case 12:
                return String0_commonMainKt.m109922i1(Res.string.f119580a);
            case 13:
                return String0_commonMainKt.m109829G0(Res.string.f119580a);
            case 14:
                return String0_commonMainKt.m109880X0(Res.string.f119580a);
            case 15:
                return String0_commonMainKt.m109965u0(Res.string.f119580a);
            case 16:
                return String0_commonMainKt.m109926j1(Res.string.f119580a);
            case 17:
                return String0_commonMainKt.m109841K0(Res.string.f119580a);
            case 18:
                return String0_commonMainKt.m109925j0(Res.string.f119580a);
            case 19:
                return String0_commonMainKt.m109856P0(Res.string.f119580a);
            case 20:
                return String0_commonMainKt.m109874V0(Res.string.f119580a);
            case 21:
                return String0_commonMainKt.m109868T0(Res.string.f119580a);
            case 22:
                return String0_commonMainKt.m109918h1(Res.string.f119580a);
            case 23:
                return String0_commonMainKt.m109859Q0(Res.string.f119580a);
            case 24:
                return String0_commonMainKt.m109945o0(Res.string.f119580a);
            case 25:
                return String0_commonMainKt.m109844L0(Res.string.f119580a);
            case 26:
                return String0_commonMainKt.m109898c1(Res.string.f119580a);
            case 27:
                return String0_commonMainKt.m109921i0(Res.string.f119580a);
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return String0_commonMainKt.m109949p0(Res.string.f119580a);
            case 29:
                return String0_commonMainKt.m109914g1(Res.string.f119580a);
            case 30:
                return String0_commonMainKt.m109853O0(Res.string.f119580a);
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                return String0_commonMainKt.m109886Z0(Res.string.f119580a);
            case 32:
                return String0_commonMainKt.m109917h0(Res.string.f119580a);
            case 33:
                return String0_commonMainKt.m109968v0(Res.string.f119580a);
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return String0_commonMainKt.m109971w0(Res.string.f119580a);
            case C24020c9.f164483J /* 35 */:
                return String0_commonMainKt.m109974x0(Res.string.f119580a);
            case 36:
                return String0_commonMainKt.m109977y0(Res.string.f119580a);
            case 37:
                return String0_commonMainKt.m109956r0(Res.string.f119580a);
            case C24020c9.f164484K /* 38 */:
                return String0_commonMainKt.m109890a1(Res.string.f119580a);
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                return String0_commonMainKt.m109877W0(Res.string.f119580a);
            case 40:
                return String0_commonMainKt.m109930k1(Res.string.f119580a);
            case 41:
                return String0_commonMainKt.m109894b1(Res.string.f119580a);
            case 42:
                return String0_commonMainKt.m109862R0(Res.string.f119580a);
            case 43:
                return String0_commonMainKt.m109913g0(Res.string.f119580a);
            case 44:
                return String0_commonMainKt.m109826F0(Res.string.f119580a);
            case 45:
                return String0_commonMainKt.m109929k0(Res.string.f119580a);
            case 46:
                return String0_commonMainKt.m109933l0(Res.string.f119580a);
            case 47:
                return String0_commonMainKt.m109902d1(Res.string.f119580a);
            case 48:
                return String0_commonMainKt.m109962t0(Res.string.f119580a);
            case 49:
                return String0_commonMainKt.m109910f1(Res.string.f119580a);
            case 50:
                return String0_commonMainKt.m109906e1(Res.string.f119580a);
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                return String0_commonMainKt.m109814B0(Res.string.f119580a);
            case IronSourceConstants.SET_USER_ID /* 52 */:
                return String0_commonMainKt.m109817C0(Res.string.f119580a);
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                return String0_commonMainKt.m109823E0(Res.string.f119580a);
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                return String0_commonMainKt.m109980z0(Res.string.f119580a);
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                return String0_commonMainKt.m109820D0(Res.string.f119580a);
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                return String0_commonMainKt.m109850N0(Res.string.f119580a);
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                return String0_commonMainKt.m109883Y0(Res.string.f119580a);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m109986d(StringRes id, Object[] args, Composer composer, int i3) {
        Intrinsics.m151744j(id, "id");
        Intrinsics.m151744j(args, "args");
        composer.mo14936q(1167009867);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1167009867, i3, -1, "com.kursx.smartbook.strings.stringResource (StringRes.kt:69)");
        }
        String strM163713f = StringResourcesKt.m163713f(m109985c(id), Arrays.copyOf(args, args.length), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return strM163713f;
    }
}
