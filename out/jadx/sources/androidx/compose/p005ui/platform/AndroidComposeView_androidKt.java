package androidx.compose.p005ui.platform;

import android.view.View;
import android.view.ViewParent;
import androidx.compose.p005ui.graphics.Matrix;
import androidx.compose.p005ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.p005ui.platform.coreshims.ViewCompatShims;
import androidx.compose.p005ui.text.input.PlatformTextInputService;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a.\u0010\t\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a2\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\".\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m150671d2 = {"Landroidx/compose/ui/graphics/Matrix;", "other", "", "i", "([F[F)V", "", "x", "y", "tmpMatrix", "j", "([FFF[F)V", "m1", "", "row", "m2", "column", "f", "([FI[FI)F", "Landroid/view/View;", "", "e", "(Landroid/view/View;Landroid/view/View;)Z", "Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "g", "(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "a", "Lkotlin/jvm/functions/Function1;", "h", "()Lkotlin/jvm/functions/Function1;", "setPlatformTextInputServiceInterceptor", "(Lkotlin/jvm/functions/Function1;)V", "platformTextInputServiceInterceptor", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidComposeView_androidKt {

    /* JADX INFO: renamed from: a */
    private static Function1 f28900a = new Function1<PlatformTextInputService, PlatformTextInputService>() { // from class: androidx.compose.ui.platform.AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlatformTextInputService invoke(PlatformTextInputService platformTextInputService) {
            return platformTextInputService;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m21063e(View view, View view2) {
        if (Intrinsics.m151739e(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static final float m21064f(float[] fArr, int i3, float[] fArr2, int i4) {
        int i5 = i3 * 4;
        return (fArr[i5] * fArr2[i4]) + (fArr[i5 + 1] * fArr2[4 + i4]) + (fArr[i5 + 2] * fArr2[8 + i4]) + (fArr[i5 + 3] * fArr2[12 + i4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final ContentCaptureSessionCompat m21065g(View view) {
        ViewCompatShims.m21524c(view, 1);
        return ViewCompatShims.m21523b(view);
    }

    /* JADX INFO: renamed from: h */
    public static final Function1 m21066h() {
        return f28900a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m21067i(float[] fArr, float[] fArr2) {
        float fM21064f = m21064f(fArr2, 0, fArr, 0);
        float fM21064f2 = m21064f(fArr2, 0, fArr, 1);
        float fM21064f3 = m21064f(fArr2, 0, fArr, 2);
        float fM21064f4 = m21064f(fArr2, 0, fArr, 3);
        float fM21064f5 = m21064f(fArr2, 1, fArr, 0);
        float fM21064f6 = m21064f(fArr2, 1, fArr, 1);
        float fM21064f7 = m21064f(fArr2, 1, fArr, 2);
        float fM21064f8 = m21064f(fArr2, 1, fArr, 3);
        float fM21064f9 = m21064f(fArr2, 2, fArr, 0);
        float fM21064f10 = m21064f(fArr2, 2, fArr, 1);
        float fM21064f11 = m21064f(fArr2, 2, fArr, 2);
        float fM21064f12 = m21064f(fArr2, 2, fArr, 3);
        float fM21064f13 = m21064f(fArr2, 3, fArr, 0);
        float fM21064f14 = m21064f(fArr2, 3, fArr, 1);
        float fM21064f15 = m21064f(fArr2, 3, fArr, 2);
        float fM21064f16 = m21064f(fArr2, 3, fArr, 3);
        fArr[0] = fM21064f;
        fArr[1] = fM21064f2;
        fArr[2] = fM21064f3;
        fArr[3] = fM21064f4;
        fArr[4] = fM21064f5;
        fArr[5] = fM21064f6;
        fArr[6] = fM21064f7;
        fArr[7] = fM21064f8;
        fArr[8] = fM21064f9;
        fArr[9] = fM21064f10;
        fArr[10] = fM21064f11;
        fArr[11] = fM21064f12;
        fArr[12] = fM21064f13;
        fArr[13] = fM21064f14;
        fArr[14] = fM21064f15;
        fArr[15] = fM21064f16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m21068j(float[] fArr, float f3, float f4, float[] fArr2) {
        Matrix.m18000h(fArr2);
        Matrix.m18009q(fArr2, f3, f4, 0.0f, 4, null);
        m21067i(fArr, fArr2);
    }
}
