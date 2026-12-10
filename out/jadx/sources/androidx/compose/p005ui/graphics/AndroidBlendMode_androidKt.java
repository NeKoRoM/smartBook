package androidx.compose.p005ui.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import com.google.api.Service;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0016\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0016\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/graphics/BlendMode;", "Landroid/graphics/PorterDuff$Mode;", "c", "(I)Landroid/graphics/PorterDuff$Mode;", "Landroid/graphics/BlendMode;", "a", "(I)Landroid/graphics/BlendMode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/BlendMode;)I", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidBlendMode_androidKt {

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26392a;

        static {
            int[] iArr = new int[BlendMode.values().length];
            try {
                iArr[BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            f26392a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final BlendMode m17547a(int i3) {
        BlendMode.Companion companion = BlendMode.INSTANCE;
        if (BlendMode.m17724F(i3, companion.m17757a())) {
            return BlendMode.CLEAR;
        }
        if (BlendMode.m17724F(i3, companion.m17780x())) {
            return BlendMode.SRC;
        }
        if (BlendMode.m17724F(i3, companion.m17763g())) {
            return BlendMode.DST;
        }
        if (BlendMode.m17724F(i3, companion.m17755B())) {
            return BlendMode.SRC_OVER;
        }
        if (BlendMode.m17724F(i3, companion.m17767k())) {
            return BlendMode.DST_OVER;
        }
        if (BlendMode.m17724F(i3, companion.m17782z())) {
            return BlendMode.SRC_IN;
        }
        if (BlendMode.m17724F(i3, companion.m17765i())) {
            return BlendMode.DST_IN;
        }
        if (BlendMode.m17724F(i3, companion.m17754A())) {
            return BlendMode.SRC_OUT;
        }
        if (BlendMode.m17724F(i3, companion.m17766j())) {
            return BlendMode.DST_OUT;
        }
        if (BlendMode.m17724F(i3, companion.m17781y())) {
            return BlendMode.SRC_ATOP;
        }
        if (BlendMode.m17724F(i3, companion.m17764h())) {
            return BlendMode.DST_ATOP;
        }
        if (BlendMode.m17724F(i3, companion.m17756C())) {
            return BlendMode.XOR;
        }
        if (BlendMode.m17724F(i3, companion.m17776t())) {
            return BlendMode.PLUS;
        }
        if (BlendMode.m17724F(i3, companion.m17773q())) {
            return BlendMode.MODULATE;
        }
        if (BlendMode.m17724F(i3, companion.m17778v())) {
            return BlendMode.SCREEN;
        }
        if (BlendMode.m17724F(i3, companion.m17775s())) {
            return BlendMode.OVERLAY;
        }
        if (BlendMode.m17724F(i3, companion.m17761e())) {
            return BlendMode.DARKEN;
        }
        if (BlendMode.m17724F(i3, companion.m17771o())) {
            return BlendMode.LIGHTEN;
        }
        if (BlendMode.m17724F(i3, companion.m17760d())) {
            return BlendMode.COLOR_DODGE;
        }
        if (BlendMode.m17724F(i3, companion.m17759c())) {
            return BlendMode.COLOR_BURN;
        }
        if (BlendMode.m17724F(i3, companion.m17769m())) {
            return BlendMode.HARD_LIGHT;
        }
        if (BlendMode.m17724F(i3, companion.m17779w())) {
            return BlendMode.SOFT_LIGHT;
        }
        if (BlendMode.m17724F(i3, companion.m17762f())) {
            return BlendMode.DIFFERENCE;
        }
        if (BlendMode.m17724F(i3, companion.m17768l())) {
            return BlendMode.EXCLUSION;
        }
        if (BlendMode.m17724F(i3, companion.m17774r())) {
            return BlendMode.MULTIPLY;
        }
        if (BlendMode.m17724F(i3, companion.m17770n())) {
            return BlendMode.HUE;
        }
        if (BlendMode.m17724F(i3, companion.m17777u())) {
            return BlendMode.SATURATION;
        }
        if (BlendMode.m17724F(i3, companion.m17758b())) {
            return BlendMode.COLOR;
        }
        return BlendMode.m17724F(i3, companion.m17772p()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    /* JADX INFO: renamed from: b */
    public static final int m17548b(BlendMode blendMode) {
        switch (WhenMappings.f26392a[blendMode.ordinal()]) {
            case 1:
                return BlendMode.INSTANCE.m17757a();
            case 2:
                return BlendMode.INSTANCE.m17780x();
            case 3:
                return BlendMode.INSTANCE.m17763g();
            case 4:
                return BlendMode.INSTANCE.m17755B();
            case 5:
                return BlendMode.INSTANCE.m17767k();
            case 6:
                return BlendMode.INSTANCE.m17782z();
            case 7:
                return BlendMode.INSTANCE.m17765i();
            case 8:
                return BlendMode.INSTANCE.m17754A();
            case 9:
                return BlendMode.INSTANCE.m17766j();
            case 10:
                return BlendMode.INSTANCE.m17781y();
            case 11:
                return BlendMode.INSTANCE.m17764h();
            case 12:
                return BlendMode.INSTANCE.m17756C();
            case 13:
                return BlendMode.INSTANCE.m17776t();
            case 14:
                return BlendMode.INSTANCE.m17773q();
            case 15:
                return BlendMode.INSTANCE.m17778v();
            case 16:
                return BlendMode.INSTANCE.m17775s();
            case 17:
                return BlendMode.INSTANCE.m17761e();
            case 18:
                return BlendMode.INSTANCE.m17771o();
            case 19:
                return BlendMode.INSTANCE.m17760d();
            case 20:
                return BlendMode.INSTANCE.m17759c();
            case 21:
                return BlendMode.INSTANCE.m17769m();
            case 22:
                return BlendMode.INSTANCE.m17779w();
            case 23:
                return BlendMode.INSTANCE.m17762f();
            case 24:
                return BlendMode.INSTANCE.m17768l();
            case 25:
                return BlendMode.INSTANCE.m17774r();
            case 26:
                return BlendMode.INSTANCE.m17770n();
            case 27:
                return BlendMode.INSTANCE.m17777u();
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return BlendMode.INSTANCE.m17758b();
            case 29:
                return BlendMode.INSTANCE.m17772p();
            default:
                return BlendMode.INSTANCE.m17755B();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final PorterDuff.Mode m17549c(int i3) {
        BlendMode.Companion companion = BlendMode.INSTANCE;
        if (BlendMode.m17724F(i3, companion.m17757a())) {
            return PorterDuff.Mode.CLEAR;
        }
        if (BlendMode.m17724F(i3, companion.m17780x())) {
            return PorterDuff.Mode.SRC;
        }
        if (BlendMode.m17724F(i3, companion.m17763g())) {
            return PorterDuff.Mode.DST;
        }
        if (BlendMode.m17724F(i3, companion.m17755B())) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (BlendMode.m17724F(i3, companion.m17767k())) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (BlendMode.m17724F(i3, companion.m17782z())) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (BlendMode.m17724F(i3, companion.m17765i())) {
            return PorterDuff.Mode.DST_IN;
        }
        if (BlendMode.m17724F(i3, companion.m17754A())) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (BlendMode.m17724F(i3, companion.m17766j())) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (BlendMode.m17724F(i3, companion.m17781y())) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (BlendMode.m17724F(i3, companion.m17764h())) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (BlendMode.m17724F(i3, companion.m17756C())) {
            return PorterDuff.Mode.XOR;
        }
        if (BlendMode.m17724F(i3, companion.m17776t())) {
            return PorterDuff.Mode.ADD;
        }
        if (BlendMode.m17724F(i3, companion.m17778v())) {
            return PorterDuff.Mode.SCREEN;
        }
        if (BlendMode.m17724F(i3, companion.m17775s())) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (BlendMode.m17724F(i3, companion.m17761e())) {
            return PorterDuff.Mode.DARKEN;
        }
        if (BlendMode.m17724F(i3, companion.m17771o())) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return BlendMode.m17724F(i3, companion.m17773q()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
