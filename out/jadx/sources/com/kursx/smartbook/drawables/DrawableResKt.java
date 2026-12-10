package com.kursx.smartbook.drawables;

import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/drawables/DrawableRes;", "id", "Lorg/jetbrains/compose/resources/DrawableResource;", "a", "(Lcom/kursx/smartbook/drawables/DrawableRes;)Lorg/jetbrains/compose/resources/DrawableResource;", "Landroidx/compose/ui/graphics/vector/ImageVector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/drawables/DrawableRes;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/ImageVector;", "drawables_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DrawableResKt {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f109075a;

        static {
            int[] iArr = new int[DrawableRes.values().length];
            try {
                iArr[DrawableRes.ic_subscription.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DrawableRes.ic_back.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DrawableRes.ic_rate_star.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DrawableRes.bg_feedback_item.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DrawableRes.ic_close_dark.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DrawableRes.ic_feedback_example.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DrawableRes.ic_onboarding_language.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DrawableRes.ic_add_word.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DrawableRes.ic_reading_mode.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[DrawableRes.ic_vertical_scroll.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[DrawableRes.ic_horizontal_scroll.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[DrawableRes.ic_search_field.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[DrawableRes.ic_expand.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[DrawableRes.ic_next.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[DrawableRes.ic_gmail.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[DrawableRes.ic_google_play.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[DrawableRes.ic_reddit.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[DrawableRes.ic_telegram.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[DrawableRes.ic_x.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[DrawableRes.ic_small_next.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[DrawableRes.ic_close.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f109075a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DrawableResource m102593a(DrawableRes id) {
        Intrinsics.m151744j(id, "id");
        switch (WhenMappings.f109075a[id.ordinal()]) {
            case 1:
                return Drawable0_commonMainKt.m102541N(Res.drawable.f109079a);
            case 2:
                return Drawable0_commonMainKt.m102590y(Res.drawable.f109079a);
            case 3:
                return Drawable0_commonMainKt.m102536I(Res.drawable.f109079a);
            case 4:
                return Drawable0_commonMainKt.m102588w(Res.drawable.f109079a);
            case 5:
                return Drawable0_commonMainKt.m102528A(Res.drawable.f109079a);
            case 6:
                return Drawable0_commonMainKt.m102530C(Res.drawable.f109079a);
            case 7:
                return Drawable0_commonMainKt.m102535H(Res.drawable.f109079a);
            case 8:
                return Drawable0_commonMainKt.m102589x(Res.drawable.f109079a);
            case 9:
                return Drawable0_commonMainKt.m102537J(Res.drawable.f109079a);
            case 10:
                return Drawable0_commonMainKt.m102543P(Res.drawable.f109079a);
            case 11:
                return Drawable0_commonMainKt.m102533F(Res.drawable.f109079a);
            case 12:
                return Drawable0_commonMainKt.m102539L(Res.drawable.f109079a);
            case 13:
                return Drawable0_commonMainKt.m102529B(Res.drawable.f109079a);
            case 14:
                return Drawable0_commonMainKt.m102534G(Res.drawable.f109079a);
            case 15:
                return Drawable0_commonMainKt.m102531D(Res.drawable.f109079a);
            case 16:
                return Drawable0_commonMainKt.m102532E(Res.drawable.f109079a);
            case 17:
                return Drawable0_commonMainKt.m102538K(Res.drawable.f109079a);
            case 18:
                return Drawable0_commonMainKt.m102542O(Res.drawable.f109079a);
            case 19:
                return Drawable0_commonMainKt.m102544Q(Res.drawable.f109079a);
            case 20:
                return Drawable0_commonMainKt.m102540M(Res.drawable.f109079a);
            case 21:
                return Drawable0_commonMainKt.m102591z(Res.drawable.f109079a);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final ImageVector m102594b(DrawableRes id, Composer composer, int i3) {
        Intrinsics.m151744j(id, "id");
        composer.mo14936q(-1808700416);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1808700416, i3, -1, "com.kursx.smartbook.drawables.vectorResource (DrawableRes.kt:32)");
        }
        ImageVector imageVectorM163635i = ImageResourcesKt.m163635i(m102593a(id), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return imageVectorM163635i;
    }
}
