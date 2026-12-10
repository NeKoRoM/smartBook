package androidx.compose.foundation;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.p005ui.graphics.Matrix;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.viewinterop.AndroidView_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001a]\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aU\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/foundation/AndroidExternalSurfaceState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidExternalSurfaceState;", "Landroidx/compose/ui/Modifier;", "modifier", "", "isOpaque", "Landroidx/compose/ui/unit/IntSize;", "surfaceSize", "Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "zOrder", "isSecure", "Lkotlin/Function1;", "Landroidx/compose/foundation/AndroidExternalSurfaceScope;", "", "Lkotlin/ExtensionFunctionType;", "onInit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier;ZJIZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "Landroidx/compose/ui/graphics/Matrix;", "transform", "a", "(Landroidx/compose/ui/Modifier;ZJ[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidExternalSurface_androidKt {
    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0132  */
    /* JADX WARN: Code duplicated, block: B:106:0x0141  */
    /* JADX WARN: Code duplicated, block: B:108:0x0147  */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:118:0x015f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0164  */
    /* JADX WARN: Code duplicated, block: B:122:0x0170  */
    /* JADX WARN: Code duplicated, block: B:124:0x0178  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0122  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x00af, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m3833a(Modifier modifier, boolean z2, long j3, float[] fArr, final Function1 function1, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        boolean z3;
        long jM23641a;
        int i6;
        Matrix matrixM17993a;
        int i7;
        int i8;
        Modifier modifier3;
        int i9;
        boolean z4;
        final long j4;
        final AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceStateM3835c;
        boolean z5;
        boolean z6;
        Object objMo14909L;
        Matrix matrixM17993a2;
        boolean zMo14911N;
        Object objMo14909L2;
        final long j5;
        final float[] fArr2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i10;
        Composer composerMo14944y = composer.mo14944y(217541314);
        int i11 = i4 & 1;
        if (i11 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                z3 = z2;
                i5 |= composerMo14944y.mo14938s(z3) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                jM23641a = j3;
                if ((i4 & 4) == 0 || !composerMo14944y.mo14941v(jM23641a)) {
                    i10 = 128;
                } else {
                    i10 = 256;
                }
                i5 |= i10;
            } else {
                jM23641a = j3;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (fArr != null) {
                    matrixM17993a = Matrix.m17993a(fArr);
                } else {
                    matrixM17993a = null;
                }
                if (composerMo14944y.mo14911N(matrixM17993a)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i11 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 4) != 0) {
                        jM23641a = IntSize.INSTANCE.m23641a();
                        i5 &= -897;
                    }
                    if (i6 != 0) {
                        i9 = i5;
                        z4 = z3;
                        j4 = jM23641a;
                        fArr = null;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(217541314, i9, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
                    }
                    androidEmbeddedExternalSurfaceStateM3835c = m3835c(composerMo14944y, 0);
                    int i13 = (i9 & 896) ^ 384;
                    boolean zMo14911N2 = composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i13 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256);
                    if ((57344 & i9) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = zMo14911N2 | z5;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z6 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1<Context, TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final TextureView invoke(Context context) {
                                TextureView textureView = new TextureView(context);
                                AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateM3835c;
                                long j6 = j4;
                                Function1 function2 = function1;
                                androidEmbeddedExternalSurfaceState.m3820g(j6);
                                function2.invoke(androidEmbeddedExternalSurfaceState);
                                textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                                return textureView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function1 function2 = (Function1) objMo14909L;
                    C0574x1320780f c0574x1320780f = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                        /* JADX INFO: renamed from: b */
                        public final void m3838b(TextureView textureView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3838b((TextureView) obj);
                            return Unit.f175455a;
                        }
                    };
                    boolean zMo14911N3 = ((i13 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256) | composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    if (fArr != null) {
                        matrixM17993a2 = Matrix.m17993a(fArr);
                    } else {
                        matrixM17993a2 = null;
                    }
                    zMo14911N = zMo14911N3 | composerMo14944y.mo14911N(matrixM17993a2);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        final long j6 = j4;
                        final boolean z7 = z4;
                        final float[] fArr3 = fArr;
                        objMo14909L2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3839b(TextureView textureView) {
                                android.graphics.Matrix matrix;
                                SurfaceTexture surfaceTexture;
                                if (!IntSize.m23635e(j6, IntSize.INSTANCE.m23641a()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                                    surfaceTexture.setDefaultBufferSize(IntSize.m23637g(j6), IntSize.m23636f(j6));
                                }
                                androidEmbeddedExternalSurfaceStateM3835c.m3820g(j6);
                                textureView.setOpaque(z7);
                                float[] fArr4 = fArr3;
                                if (fArr4 != null) {
                                    matrix = androidEmbeddedExternalSurfaceStateM3835c.getMatrix();
                                    AndroidMatrixConversions_androidKt.m17607a(matrix, fArr4);
                                } else {
                                    matrix = null;
                                }
                                textureView.setTransform(matrix);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3839b((TextureView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    AndroidView_androidKt.m23770b(function2, modifier3, c0574x1320780f, null, (Function1) objMo14909L2, composerMo14944y, ((i9 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z3 = z4;
                    j5 = j4;
                    fArr2 = fArr;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    modifier3 = modifier2;
                }
                i9 = i5;
                z4 = z3;
                j4 = jM23641a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(217541314, i9, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
                }
                androidEmbeddedExternalSurfaceStateM3835c = m3835c(composerMo14944y, 0);
                int i14 = (i9 & 896) ^ 384;
                boolean zMo14911N4 = composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i14 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256);
                if ((57344 & i9) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zMo14911N4 | z5;
                objMo14909L = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L = new Function1<Context, TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final TextureView invoke(Context context) {
                            TextureView textureView = new TextureView(context);
                            AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateM3835c;
                            long j7 = j4;
                            Function1 function3 = function1;
                            androidEmbeddedExternalSurfaceState.m3820g(j7);
                            function3.invoke(androidEmbeddedExternalSurfaceState);
                            textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                            return textureView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<Context, TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final TextureView invoke(Context context) {
                            TextureView textureView = new TextureView(context);
                            AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateM3835c;
                            long j7 = j4;
                            Function1 function3 = function1;
                            androidEmbeddedExternalSurfaceState.m3820g(j7);
                            function3.invoke(androidEmbeddedExternalSurfaceState);
                            textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                            return textureView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function1 function3 = (Function1) objMo14909L;
                C0574x1320780f c0574x1320780f2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                    /* JADX INFO: renamed from: b */
                    public final void m3838b(TextureView textureView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3838b((TextureView) obj);
                        return Unit.f175455a;
                    }
                };
                boolean zMo14911N5 = ((i14 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256) | composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                if (fArr != null) {
                    matrixM17993a2 = Matrix.m17993a(fArr);
                } else {
                    matrixM17993a2 = null;
                }
                zMo14911N = zMo14911N5 | composerMo14944y.mo14911N(matrixM17993a2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    final long j7 = j4;
                    final boolean z8 = z4;
                    final float[] fArr4 = fArr;
                    objMo14909L2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3839b(TextureView textureView) {
                            android.graphics.Matrix matrix;
                            SurfaceTexture surfaceTexture;
                            if (!IntSize.m23635e(j7, IntSize.INSTANCE.m23641a()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                                surfaceTexture.setDefaultBufferSize(IntSize.m23637g(j7), IntSize.m23636f(j7));
                            }
                            androidEmbeddedExternalSurfaceStateM3835c.m3820g(j7);
                            textureView.setOpaque(z8);
                            float[] fArr5 = fArr4;
                            if (fArr5 != null) {
                                matrix = androidEmbeddedExternalSurfaceStateM3835c.getMatrix();
                                AndroidMatrixConversions_androidKt.m17607a(matrix, fArr5);
                            } else {
                                matrix = null;
                            }
                            textureView.setTransform(matrix);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3839b((TextureView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final long j8 = j4;
                    final boolean z9 = z4;
                    final float[] fArr5 = fArr;
                    objMo14909L2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3839b(TextureView textureView) {
                            android.graphics.Matrix matrix;
                            SurfaceTexture surfaceTexture;
                            if (!IntSize.m23635e(j8, IntSize.INSTANCE.m23641a()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                                surfaceTexture.setDefaultBufferSize(IntSize.m23637g(j8), IntSize.m23636f(j8));
                            }
                            androidEmbeddedExternalSurfaceStateM3835c.m3820g(j8);
                            textureView.setOpaque(z9);
                            float[] fArr6 = fArr5;
                            if (fArr6 != null) {
                                matrix = androidEmbeddedExternalSurfaceStateM3835c.getMatrix();
                                AndroidMatrixConversions_androidKt.m17607a(matrix, fArr6);
                            } else {
                                matrix = null;
                            }
                            textureView.setTransform(matrix);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3839b((TextureView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                AndroidView_androidKt.m23770b(function3, modifier3, c0574x1320780f2, null, (Function1) objMo14909L2, composerMo14944y, ((i9 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z3 = z4;
                j5 = j4;
                fArr2 = fArr;
            } else {
                composerMo14944y.mo14930k();
                fArr2 = fArr;
                modifier3 = modifier2;
                j5 = jM23641a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final boolean z10 = z3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3840b(Composer composer2, int i15) {
                        AndroidExternalSurface_androidKt.m3833a(modifier4, z10, j5, fArr2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3840b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        z3 = z2;
        if ((i3 & 384) == 0) {
            jM23641a = j3;
            if ((i4 & 4) == 0) {
                i10 = 128;
            } else {
                i10 = 128;
            }
            i5 |= i10;
        } else {
            jM23641a = j3;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (fArr != null) {
                matrixM17993a = Matrix.m17993a(fArr);
            } else {
                matrixM17993a = null;
            }
            if (composerMo14944y.mo14911N(matrixM17993a)) {
                i7 = C13781a.f101803n;
            } else {
                i7 = 1024;
            }
            i5 |= i7;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i5 |= i8;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z3 = true;
                }
                if ((i4 & 4) != 0) {
                    jM23641a = IntSize.INSTANCE.m23641a();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                    fArr = null;
                } else {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z3 = true;
                }
                if ((i4 & 4) != 0) {
                    jM23641a = IntSize.INSTANCE.m23641a();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                    fArr = null;
                } else {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(217541314, i9, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
            }
            androidEmbeddedExternalSurfaceStateM3835c = m3835c(composerMo14944y, 0);
            int i15 = (i9 & 896) ^ 384;
            boolean zMo14911N6 = composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i15 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256);
            if ((57344 & i9) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zMo14911N6 | z5;
            objMo14909L = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L = new Function1<Context, TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final TextureView invoke(Context context) {
                        TextureView textureView = new TextureView(context);
                        AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateM3835c;
                        long j9 = j4;
                        Function1 function4 = function1;
                        androidEmbeddedExternalSurfaceState.m3820g(j9);
                        function4.invoke(androidEmbeddedExternalSurfaceState);
                        textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                        return textureView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<Context, TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final TextureView invoke(Context context) {
                        TextureView textureView = new TextureView(context);
                        AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateM3835c;
                        long j9 = j4;
                        Function1 function4 = function1;
                        androidEmbeddedExternalSurfaceState.m3820g(j9);
                        function4.invoke(androidEmbeddedExternalSurfaceState);
                        textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                        return textureView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function1 function4 = (Function1) objMo14909L;
            C0574x1320780f c0574x1320780f3 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                /* JADX INFO: renamed from: b */
                public final void m3838b(TextureView textureView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3838b((TextureView) obj);
                    return Unit.f175455a;
                }
            };
            boolean zMo14911N7 = ((i15 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256) | composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            if (fArr != null) {
                matrixM17993a2 = Matrix.m17993a(fArr);
            } else {
                matrixM17993a2 = null;
            }
            zMo14911N = zMo14911N7 | composerMo14944y.mo14911N(matrixM17993a2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                final long j9 = j4;
                final boolean z11 = z4;
                final float[] fArr6 = fArr;
                objMo14909L2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3839b(TextureView textureView) {
                        android.graphics.Matrix matrix;
                        SurfaceTexture surfaceTexture;
                        if (!IntSize.m23635e(j9, IntSize.INSTANCE.m23641a()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                            surfaceTexture.setDefaultBufferSize(IntSize.m23637g(j9), IntSize.m23636f(j9));
                        }
                        androidEmbeddedExternalSurfaceStateM3835c.m3820g(j9);
                        textureView.setOpaque(z11);
                        float[] fArr7 = fArr6;
                        if (fArr7 != null) {
                            matrix = androidEmbeddedExternalSurfaceStateM3835c.getMatrix();
                            AndroidMatrixConversions_androidKt.m17607a(matrix, fArr7);
                        } else {
                            matrix = null;
                        }
                        textureView.setTransform(matrix);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3839b((TextureView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final long j10 = j4;
                final boolean z12 = z4;
                final float[] fArr7 = fArr;
                objMo14909L2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3839b(TextureView textureView) {
                        android.graphics.Matrix matrix;
                        SurfaceTexture surfaceTexture;
                        if (!IntSize.m23635e(j10, IntSize.INSTANCE.m23641a()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                            surfaceTexture.setDefaultBufferSize(IntSize.m23637g(j10), IntSize.m23636f(j10));
                        }
                        androidEmbeddedExternalSurfaceStateM3835c.m3820g(j10);
                        textureView.setOpaque(z12);
                        float[] fArr8 = fArr7;
                        if (fArr8 != null) {
                            matrix = androidEmbeddedExternalSurfaceStateM3835c.getMatrix();
                            AndroidMatrixConversions_androidKt.m17607a(matrix, fArr8);
                        } else {
                            matrix = null;
                        }
                        textureView.setTransform(matrix);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3839b((TextureView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            AndroidView_androidKt.m23770b(function4, modifier3, c0574x1320780f3, null, (Function1) objMo14909L2, composerMo14944y, ((i9 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z3 = z4;
            j5 = j4;
            fArr2 = fArr;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z3 = true;
                }
                if ((i4 & 4) != 0) {
                    jM23641a = IntSize.INSTANCE.m23641a();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                    fArr = null;
                } else {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z3 = true;
                }
                if ((i4 & 4) != 0) {
                    jM23641a = IntSize.INSTANCE.m23641a();
                    i5 &= -897;
                }
                if (i6 != 0) {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                    fArr = null;
                } else {
                    i9 = i5;
                    z4 = z3;
                    j4 = jM23641a;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(217541314, i9, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
            }
            androidEmbeddedExternalSurfaceStateM3835c = m3835c(composerMo14944y, 0);
            int i16 = (i9 & 896) ^ 384;
            boolean zMo14911N8 = composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i16 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256);
            if ((57344 & i9) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zMo14911N8 | z5;
            objMo14909L = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L = new Function1<Context, TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final TextureView invoke(Context context) {
                        TextureView textureView = new TextureView(context);
                        AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateM3835c;
                        long j11 = j4;
                        Function1 function5 = function1;
                        androidEmbeddedExternalSurfaceState.m3820g(j11);
                        function5.invoke(androidEmbeddedExternalSurfaceState);
                        textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                        return textureView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<Context, TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final TextureView invoke(Context context) {
                        TextureView textureView = new TextureView(context);
                        AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateM3835c;
                        long j11 = j4;
                        Function1 function5 = function1;
                        androidEmbeddedExternalSurfaceState.m3820g(j11);
                        function5.invoke(androidEmbeddedExternalSurfaceState);
                        textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                        return textureView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function1 function5 = (Function1) objMo14909L;
            C0574x1320780f c0574x1320780f4 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                /* JADX INFO: renamed from: b */
                public final void m3838b(TextureView textureView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3838b((TextureView) obj);
                    return Unit.f175455a;
                }
            };
            boolean zMo14911N9 = ((i16 <= 256 && composerMo14944y.mo14941v(j4)) || (i9 & 384) == 256) | composerMo14944y.mo14911N(androidEmbeddedExternalSurfaceStateM3835c) | ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            if (fArr != null) {
                matrixM17993a2 = Matrix.m17993a(fArr);
            } else {
                matrixM17993a2 = null;
            }
            zMo14911N = zMo14911N9 | composerMo14944y.mo14911N(matrixM17993a2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                final long j11 = j4;
                final boolean z13 = z4;
                final float[] fArr8 = fArr;
                objMo14909L2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3839b(TextureView textureView) {
                        android.graphics.Matrix matrix;
                        SurfaceTexture surfaceTexture;
                        if (!IntSize.m23635e(j11, IntSize.INSTANCE.m23641a()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                            surfaceTexture.setDefaultBufferSize(IntSize.m23637g(j11), IntSize.m23636f(j11));
                        }
                        androidEmbeddedExternalSurfaceStateM3835c.m3820g(j11);
                        textureView.setOpaque(z13);
                        float[] fArr9 = fArr8;
                        if (fArr9 != null) {
                            matrix = androidEmbeddedExternalSurfaceStateM3835c.getMatrix();
                            AndroidMatrixConversions_androidKt.m17607a(matrix, fArr9);
                        } else {
                            matrix = null;
                        }
                        textureView.setTransform(matrix);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3839b((TextureView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final long j12 = j4;
                final boolean z14 = z4;
                final float[] fArr9 = fArr;
                objMo14909L2 = new Function1<TextureView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3839b(TextureView textureView) {
                        android.graphics.Matrix matrix;
                        SurfaceTexture surfaceTexture;
                        if (!IntSize.m23635e(j12, IntSize.INSTANCE.m23641a()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                            surfaceTexture.setDefaultBufferSize(IntSize.m23637g(j12), IntSize.m23636f(j12));
                        }
                        androidEmbeddedExternalSurfaceStateM3835c.m3820g(j12);
                        textureView.setOpaque(z14);
                        float[] fArr10 = fArr9;
                        if (fArr10 != null) {
                            matrix = androidEmbeddedExternalSurfaceStateM3835c.getMatrix();
                            AndroidMatrixConversions_androidKt.m17607a(matrix, fArr10);
                        } else {
                            matrix = null;
                        }
                        textureView.setTransform(matrix);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3839b((TextureView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            AndroidView_androidKt.m23770b(function5, modifier3, c0574x1320780f4, null, (Function1) objMo14909L2, composerMo14944y, ((i9 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z3 = z4;
            j5 = j4;
            fArr2 = fArr;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final boolean z15 = z3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3840b(Composer composer2, int i17) {
                    AndroidExternalSurface_androidKt.m3833a(modifier5, z15, j5, fArr2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3840b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012d  */
    /* JADX WARN: Code duplicated, block: B:102:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x013b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0143  */
    /* JADX WARN: Code duplicated, block: B:110:0x0158  */
    /* JADX WARN: Code duplicated, block: B:112:0x015e  */
    /* JADX WARN: Code duplicated, block: B:118:0x016b  */
    /* JADX WARN: Code duplicated, block: B:119:0x016d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0177  */
    /* JADX WARN: Code duplicated, block: B:126:0x0181  */
    /* JADX WARN: Code duplicated, block: B:129:0x0189  */
    /* JADX WARN: Code duplicated, block: B:131:0x0191  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:138:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7 A[PHI: r2 r3 r4 r12 r15
      0x00e7: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v7 androidx.compose.ui.Modifier) binds: [B:94:0x010d, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r3v11 boolean) = (r3v5 boolean), (r3v12 boolean) binds: [B:94:0x010d, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r4v20 int) = (r4v16 int), (r4v21 int) binds: [B:94:0x010d, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r12v13 long) = (r12v2 long), (r12v1 long) binds: [B:94:0x010d, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r15v6 int) = (r15v3 int), (r15v2 int) binds: [B:94:0x010d, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x011c  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x00cb, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public static final void m3834b(Modifier modifier, boolean z2, long j3, int i3, boolean z3, final Function1 function1, Composer composer, final int i4, final int i5) {
        Modifier modifier2;
        int i6;
        boolean z4;
        long jM23641a;
        int i7;
        int iM3830a;
        int i8;
        int i9;
        boolean z5;
        int i10;
        int i11;
        Modifier modifier3;
        boolean z6;
        int i12;
        boolean z7;
        int i13;
        final long j4;
        final AndroidExternalSurfaceState androidExternalSurfaceStateM3836d;
        boolean z8;
        boolean zMo14911N;
        Object objMo14909L;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objMo14909L2;
        final long j5;
        final int i14;
        final boolean z12;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i15;
        Composer composerMo14944y = composer.mo14944y(640888974);
        int i16 = i5 & 1;
        if (i16 != 0) {
            i6 = i4 | 6;
            modifier2 = modifier;
        } else if ((i4 & 6) == 0) {
            modifier2 = modifier;
            i6 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i4;
        } else {
            modifier2 = modifier;
            i6 = i4;
        }
        int i17 = i5 & 2;
        if (i17 == 0) {
            if ((i4 & 48) == 0) {
                z4 = z2;
                i6 |= composerMo14944y.mo14938s(z4) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                jM23641a = j3;
                if ((i5 & 4) == 0 || !composerMo14944y.mo14941v(jM23641a)) {
                    i15 = 128;
                } else {
                    i15 = 256;
                }
                i6 |= i15;
            } else {
                jM23641a = j3;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i4 & 3072) == 0) {
                    iM3830a = i3;
                    if (composerMo14944y.mo14940u(iM3830a)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                if (i9 != 0) {
                    if ((i4 & 24576) == 0) {
                        z5 = z3;
                        if (composerMo14944y.mo14938s(z5)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i6 |= i10;
                    }
                    if ((i5 & 32) != 0) {
                        i6 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function1)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i6 |= i11;
                    }
                    if ((i6 & 74899) == 74898 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i4 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i16 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i17 != 0) {
                                z4 = true;
                            }
                            if ((i5 & 4) != 0) {
                                i6 &= -897;
                                jM23641a = IntSize.INSTANCE.m23641a();
                            }
                            if (i7 != 0) {
                                iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                            }
                            z6 = z4;
                            if (i9 != 0) {
                                i12 = iM3830a;
                                z7 = false;
                            }
                            i13 = i6;
                            j4 = jM23641a;
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                            }
                            androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                            if ((458752 & i13) == 131072) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final SurfaceView invoke(Context context) {
                                        SurfaceView surfaceView = new SurfaceView(context);
                                        Function1 function2 = function1;
                                        AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                        function2.invoke(androidExternalSurfaceState);
                                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                        return surfaceView;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            Function1 function2 = (Function1) objMo14909L;
                            AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                                /* JADX INFO: renamed from: b */
                                public final void m3842b(SurfaceView surfaceView) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m3842b((SurfaceView) obj);
                                    return Unit.f175455a;
                                }
                            };
                            boolean z13 = (((i13 & 896) ^ 384) <= 256 && composerMo14944y.mo14941v(j4)) || (i13 & 384) == 256;
                            if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            boolean z14 = z13 | z9;
                            if ((i13 & 7168) == 2048) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            z11 = z14 | z10 | ((57344 & i13) == 16384);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (z11 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                final boolean z15 = z6;
                                final int i18 = i12;
                                final boolean z16 = z7;
                                objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m3843b(SurfaceView surfaceView) {
                                        if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                            surfaceView.getHolder().setSizeFromLayout();
                                        } else {
                                            surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                        }
                                        surfaceView.getHolder().setFormat(z15 ? -1 : -3);
                                        int i19 = i18;
                                        AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                        if (AndroidExternalSurfaceZOrder.m3826f(i19, companion.m3830a())) {
                                            surfaceView.setZOrderOnTop(false);
                                        } else if (AndroidExternalSurfaceZOrder.m3826f(i19, companion.m3831b())) {
                                            surfaceView.setZOrderMediaOverlay(true);
                                        } else if (AndroidExternalSurfaceZOrder.m3826f(i19, companion.m3832c())) {
                                            surfaceView.setZOrderOnTop(true);
                                        }
                                        surfaceView.setSecure(z16);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m3843b((SurfaceView) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            AndroidView_androidKt.m23770b(function2, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$2, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            z4 = z6;
                            j5 = j4;
                            i14 = i12;
                            z12 = z7;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & 4) != 0) {
                                i6 &= -897;
                            }
                            modifier3 = modifier2;
                            z6 = z4;
                        }
                        z7 = z5;
                        i12 = iM3830a;
                        i13 = i6;
                        j4 = jM23641a;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                        if ((458752 & i13) == 131072) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14911N) {
                            objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final SurfaceView invoke(Context context) {
                                    SurfaceView surfaceView = new SurfaceView(context);
                                    Function1 function3 = function1;
                                    AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                    function3.invoke(androidExternalSurfaceState);
                                    surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                    return surfaceView;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final SurfaceView invoke(Context context) {
                                    SurfaceView surfaceView = new SurfaceView(context);
                                    Function1 function3 = function1;
                                    AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                    function3.invoke(androidExternalSurfaceState);
                                    surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                    return surfaceView;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        Function1 function3 = (Function1) objMo14909L;
                        AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$3 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: b */
                            public final void m3842b(SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3842b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        if (((i13 & 896) ^ 384) <= 256) {
                        }
                        if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z17 = z13 | z9;
                        if ((i13 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z11 = z17 | z10 | ((57344 & i13) == 16384);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (z11) {
                            final boolean z18 = z6;
                            final int i19 = i12;
                            final boolean z19 = z7;
                            objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m3843b(SurfaceView surfaceView) {
                                    if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    } else {
                                        surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                    }
                                    surfaceView.getHolder().setFormat(z18 ? -1 : -3);
                                    int i110 = i19;
                                    AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                    if (AndroidExternalSurfaceZOrder.m3826f(i110, companion.m3830a())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (AndroidExternalSurfaceZOrder.m3826f(i110, companion.m3831b())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (AndroidExternalSurfaceZOrder.m3826f(i110, companion.m3832c())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z19);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m3843b((SurfaceView) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            final boolean z110 = z6;
                            final int i110 = i12;
                            final boolean z111 = z7;
                            objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m3843b(SurfaceView surfaceView) {
                                    if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    } else {
                                        surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                    }
                                    surfaceView.getHolder().setFormat(z110 ? -1 : -3);
                                    int i111 = i110;
                                    AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                    if (AndroidExternalSurfaceZOrder.m3826f(i111, companion.m3830a())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (AndroidExternalSurfaceZOrder.m3826f(i111, companion.m3831b())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (AndroidExternalSurfaceZOrder.m3826f(i111, companion.m3832c())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z111);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m3843b((SurfaceView) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        AndroidView_androidKt.m23770b(function3, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$3, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z4 = z6;
                        j5 = j4;
                        i14 = i12;
                        z12 = z7;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier2;
                        j5 = jM23641a;
                        z12 = z5;
                        i14 = iM3830a;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier3;
                        final boolean z20 = z4;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3844b(Composer composer2, int i20) {
                                AndroidExternalSurface_androidKt.m3834b(modifier4, z20, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m3844b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                z5 = z3;
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    }
                    i13 = i6;
                    j4 = jM23641a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                    if ((458752 & i13) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function4 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function4.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function4 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function4.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function1 function4 = (Function1) objMo14909L;
                    AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$4 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: b */
                        public final void m3842b(SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3842b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z112 = z13 | z9;
                    if ((i13 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z112 | z10 | ((57344 & i13) == 16384);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z11) {
                        final boolean z113 = z6;
                        final int i111 = i12;
                        final boolean z114 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z113 ? -1 : -3);
                                int i112 = i111;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i112, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i112, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i112, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final boolean z115 = z6;
                        final int i112 = i12;
                        final boolean z116 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z115 ? -1 : -3);
                                int i113 = i112;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i113, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i113, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i113, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    AndroidView_androidKt.m23770b(function4, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$4, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z6;
                    j5 = j4;
                    i14 = i12;
                    z12 = z7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    }
                    i13 = i6;
                    j4 = jM23641a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                    if ((458752 & i13) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function5 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function5.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function5 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function5.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function1 function5 = (Function1) objMo14909L;
                    AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$5 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: b */
                        public final void m3842b(SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3842b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z117 = z13 | z9;
                    if ((i13 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z117 | z10 | ((57344 & i13) == 16384);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z11) {
                        final boolean z118 = z6;
                        final int i113 = i12;
                        final boolean z119 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z118 ? -1 : -3);
                                int i114 = i113;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i114, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i114, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i114, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final boolean z1110 = z6;
                        final int i114 = i12;
                        final boolean z1111 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z1110 ? -1 : -3);
                                int i115 = i114;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i115, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i115, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i115, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    AndroidView_androidKt.m23770b(function5, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$5, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z6;
                    j5 = j4;
                    i14 = i12;
                    z12 = z7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier3;
                    final boolean z21 = z4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3844b(Composer composer2, int i20) {
                            AndroidExternalSurface_androidKt.m3834b(modifier5, z21, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3844b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            iM3830a = i3;
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    }
                    i13 = i6;
                    j4 = jM23641a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                    if ((458752 & i13) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function6 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function6.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function6 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function6.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function1 function6 = (Function1) objMo14909L;
                    AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$6 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: b */
                        public final void m3842b(SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3842b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z1112 = z13 | z9;
                    if ((i13 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z1112 | z10 | ((57344 & i13) == 16384);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z11) {
                        final boolean z1113 = z6;
                        final int i115 = i12;
                        final boolean z1114 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z1113 ? -1 : -3);
                                int i116 = i115;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i116, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i116, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i116, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final boolean z1115 = z6;
                        final int i116 = i12;
                        final boolean z1116 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z1115 ? -1 : -3);
                                int i117 = i116;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i117, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i117, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i117, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    AndroidView_androidKt.m23770b(function6, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$6, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z6;
                    j5 = j4;
                    i14 = i12;
                    z12 = z7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    }
                    i13 = i6;
                    j4 = jM23641a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                    if ((458752 & i13) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function7 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function7.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function7 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function7.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function1 function7 = (Function1) objMo14909L;
                    AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$7 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: b */
                        public final void m3842b(SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3842b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z1117 = z13 | z9;
                    if ((i13 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z1117 | z10 | ((57344 & i13) == 16384);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z11) {
                        final boolean z1118 = z6;
                        final int i117 = i12;
                        final boolean z1119 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z1118 ? -1 : -3);
                                int i118 = i117;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i118, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i118, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i118, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final boolean z11110 = z6;
                        final int i118 = i12;
                        final boolean z11111 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z11110 ? -1 : -3);
                                int i119 = i118;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i119, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i119, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i119, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    AndroidView_androidKt.m23770b(function7, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$7, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z6;
                    j5 = j4;
                    i14 = i12;
                    z12 = z7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier3;
                    final boolean z22 = z4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3844b(Composer composer2, int i20) {
                            AndroidExternalSurface_androidKt.m3834b(modifier6, z22, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3844b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            z5 = z3;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                }
                i13 = i6;
                j4 = jM23641a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                if ((458752 & i13) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function8 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function8.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function8 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function8.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function1 function8 = (Function1) objMo14909L;
                AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$8 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: b */
                    public final void m3842b(SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3842b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                if (((i13 & 896) ^ 384) <= 256) {
                }
                if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z11112 = z13 | z9;
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z11112 | z10 | ((57344 & i13) == 16384);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z11) {
                    final boolean z11113 = z6;
                    final int i119 = i12;
                    final boolean z11114 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z11113 ? -1 : -3);
                            int i1110 = i119;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i1110, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1110, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1110, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11114);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final boolean z11115 = z6;
                    final int i1110 = i12;
                    final boolean z11116 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z11115 ? -1 : -3);
                            int i1111 = i1110;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i1111, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1111, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1111, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11116);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                AndroidView_androidKt.m23770b(function8, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$8, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z6;
                j5 = j4;
                i14 = i12;
                z12 = z7;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                }
                i13 = i6;
                j4 = jM23641a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                if ((458752 & i13) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function9 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function9.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function9 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function9.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function1 function9 = (Function1) objMo14909L;
                AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$9 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: b */
                    public final void m3842b(SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3842b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                if (((i13 & 896) ^ 384) <= 256) {
                }
                if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z11117 = z13 | z9;
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z11117 | z10 | ((57344 & i13) == 16384);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z11) {
                    final boolean z11118 = z6;
                    final int i1111 = i12;
                    final boolean z11119 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z11118 ? -1 : -3);
                            int i1112 = i1111;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i1112, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1112, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1112, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11119);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final boolean z111110 = z6;
                    final int i1112 = i12;
                    final boolean z111111 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z111110 ? -1 : -3);
                            int i1113 = i1112;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i1113, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1113, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1113, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z111111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                AndroidView_androidKt.m23770b(function9, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$9, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z6;
                j5 = j4;
                i14 = i12;
                z12 = z7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier3;
                final boolean z23 = z4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3844b(Composer composer2, int i20) {
                        AndroidExternalSurface_androidKt.m3834b(modifier7, z23, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3844b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        z4 = z2;
        if ((i4 & 384) == 0) {
            jM23641a = j3;
            if ((i5 & 4) == 0) {
                i15 = 128;
            } else {
                i15 = 128;
            }
            i6 |= i15;
        } else {
            jM23641a = j3;
        }
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i4 & 3072) == 0) {
                iM3830a = i3;
                if (composerMo14944y.mo14940u(iM3830a)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i4 & 24576) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function1)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i6 |= i11;
                }
                if ((i6 & 74899) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    }
                    i13 = i6;
                    j4 = jM23641a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                    if ((458752 & i13) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function10 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function10.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function10 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function10.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function1 function10 = (Function1) objMo14909L;
                    AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$10 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: b */
                        public final void m3842b(SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3842b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z111112 = z13 | z9;
                    if ((i13 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z111112 | z10 | ((57344 & i13) == 16384);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z11) {
                        final boolean z111113 = z6;
                        final int i1113 = i12;
                        final boolean z111114 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z111113 ? -1 : -3);
                                int i1114 = i1113;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i1114, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1114, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1114, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111114);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final boolean z111115 = z6;
                        final int i1114 = i12;
                        final boolean z111116 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z111115 ? -1 : -3);
                                int i1115 = i1114;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i1115, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1115, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1115, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111116);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    AndroidView_androidKt.m23770b(function10, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$10, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z6;
                    j5 = j4;
                    i14 = i12;
                    z12 = z7;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i4 & 1) != 0) {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    } else {
                        if (i16 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                            jM23641a = IntSize.INSTANCE.m23641a();
                        }
                        if (i7 != 0) {
                            iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                        }
                        z6 = z4;
                        if (i9 != 0) {
                            i12 = iM3830a;
                            z7 = false;
                        } else {
                            z7 = z5;
                            i12 = iM3830a;
                        }
                    }
                    i13 = i6;
                    j4 = jM23641a;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                    if ((458752 & i13) == 131072) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14911N) {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function11 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function11.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final SurfaceView invoke(Context context) {
                                SurfaceView surfaceView = new SurfaceView(context);
                                Function1 function11 = function1;
                                AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                                function11.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    Function1 function11 = (Function1) objMo14909L;
                    AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$11 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: b */
                        public final void m3842b(SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3842b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    if (((i13 & 896) ^ 384) <= 256) {
                    }
                    if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z111117 = z13 | z9;
                    if ((i13 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = z111117 | z10 | ((57344 & i13) == 16384);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z11) {
                        final boolean z111118 = z6;
                        final int i1115 = i12;
                        final boolean z111119 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z111118 ? -1 : -3);
                                int i1116 = i1115;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i1116, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1116, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1116, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111119);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        final boolean z1111110 = z6;
                        final int i1116 = i12;
                        final boolean z1111111 = z7;
                        objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m3843b(SurfaceView surfaceView) {
                                if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                    surfaceView.getHolder().setSizeFromLayout();
                                } else {
                                    surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                                }
                                surfaceView.getHolder().setFormat(z1111110 ? -1 : -3);
                                int i1117 = i1116;
                                AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                                if (AndroidExternalSurfaceZOrder.m3826f(i1117, companion.m3830a())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1117, companion.m3831b())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (AndroidExternalSurfaceZOrder.m3826f(i1117, companion.m3832c())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1111111);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m3843b((SurfaceView) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    AndroidView_androidKt.m23770b(function11, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$11, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z4 = z6;
                    j5 = j4;
                    i14 = i12;
                    z12 = z7;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier3;
                    final boolean z24 = z4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3844b(Composer composer2, int i20) {
                            AndroidExternalSurface_androidKt.m3834b(modifier8, z24, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m3844b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            z5 = z3;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                }
                i13 = i6;
                j4 = jM23641a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                if ((458752 & i13) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function12 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function12.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function12 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function12.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function1 function12 = (Function1) objMo14909L;
                AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$12 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: b */
                    public final void m3842b(SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3842b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                if (((i13 & 896) ^ 384) <= 256) {
                }
                if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z1111112 = z13 | z9;
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z1111112 | z10 | ((57344 & i13) == 16384);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z11) {
                    final boolean z1111113 = z6;
                    final int i1117 = i12;
                    final boolean z1111114 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z1111113 ? -1 : -3);
                            int i1118 = i1117;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i1118, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1118, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1118, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111114);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final boolean z1111115 = z6;
                    final int i1118 = i12;
                    final boolean z1111116 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z1111115 ? -1 : -3);
                            int i1119 = i1118;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i1119, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1119, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i1119, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111116);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                AndroidView_androidKt.m23770b(function12, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$12, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z6;
                j5 = j4;
                i14 = i12;
                z12 = z7;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                }
                i13 = i6;
                j4 = jM23641a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                if ((458752 & i13) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function13 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function13.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function13 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function13.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function1 function13 = (Function1) objMo14909L;
                AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$13 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: b */
                    public final void m3842b(SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3842b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                if (((i13 & 896) ^ 384) <= 256) {
                }
                if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z1111117 = z13 | z9;
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z1111117 | z10 | ((57344 & i13) == 16384);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z11) {
                    final boolean z1111118 = z6;
                    final int i1119 = i12;
                    final boolean z1111119 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z1111118 ? -1 : -3);
                            int i11110 = i1119;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i11110, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11110, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11110, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111119);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final boolean z11111110 = z6;
                    final int i11110 = i12;
                    final boolean z11111111 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z11111110 ? -1 : -3);
                            int i11111 = i11110;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i11111, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11111, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11111, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11111111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                AndroidView_androidKt.m23770b(function13, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$13, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z6;
                j5 = j4;
                i14 = i12;
                z12 = z7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier3;
                final boolean z25 = z4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3844b(Composer composer2, int i20) {
                        AndroidExternalSurface_androidKt.m3834b(modifier9, z25, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3844b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        iM3830a = i3;
        i9 = i5 & 16;
        if (i9 != 0) {
            if ((i4 & 24576) == 0) {
                z5 = z3;
                if (composerMo14944y.mo14938s(z5)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i6 |= i10;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i6 |= i11;
            }
            if ((i6 & 74899) == 74898) {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                }
                i13 = i6;
                j4 = jM23641a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                if ((458752 & i13) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function14 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function14.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function14 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function14.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function1 function14 = (Function1) objMo14909L;
                AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$14 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: b */
                    public final void m3842b(SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3842b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                if (((i13 & 896) ^ 384) <= 256) {
                }
                if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z11111112 = z13 | z9;
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z11111112 | z10 | ((57344 & i13) == 16384);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z11) {
                    final boolean z11111113 = z6;
                    final int i11111 = i12;
                    final boolean z11111114 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z11111113 ? -1 : -3);
                            int i11112 = i11111;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i11112, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11112, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11112, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11111114);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final boolean z11111115 = z6;
                    final int i11112 = i12;
                    final boolean z11111116 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z11111115 ? -1 : -3);
                            int i11113 = i11112;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i11113, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11113, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11113, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11111116);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                AndroidView_androidKt.m23770b(function14, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$14, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z6;
                j5 = j4;
                i14 = i12;
                z12 = z7;
            } else {
                composerMo14944y.mo14912O();
                if ((i4 & 1) != 0) {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                } else {
                    if (i16 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 4) != 0) {
                        i6 &= -897;
                        jM23641a = IntSize.INSTANCE.m23641a();
                    }
                    if (i7 != 0) {
                        iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                    }
                    z6 = z4;
                    if (i9 != 0) {
                        i12 = iM3830a;
                        z7 = false;
                    } else {
                        z7 = z5;
                        i12 = iM3830a;
                    }
                }
                i13 = i6;
                j4 = jM23641a;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
                if ((458752 & i13) == 131072) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function15 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function15.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final SurfaceView invoke(Context context) {
                            SurfaceView surfaceView = new SurfaceView(context);
                            Function1 function15 = function1;
                            AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                            function15.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                Function1 function15 = (Function1) objMo14909L;
                AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$15 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: b */
                    public final void m3842b(SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3842b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                if (((i13 & 896) ^ 384) <= 256) {
                }
                if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z11111117 = z13 | z9;
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z11111117 | z10 | ((57344 & i13) == 16384);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z11) {
                    final boolean z11111118 = z6;
                    final int i11113 = i12;
                    final boolean z11111119 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z11111118 ? -1 : -3);
                            int i11114 = i11113;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i11114, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11114, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11114, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11111119);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final boolean z111111110 = z6;
                    final int i11114 = i12;
                    final boolean z111111111 = z7;
                    objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m3843b(SurfaceView surfaceView) {
                            if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                                surfaceView.getHolder().setSizeFromLayout();
                            } else {
                                surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                            }
                            surfaceView.getHolder().setFormat(z111111110 ? -1 : -3);
                            int i11115 = i11114;
                            AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                            if (AndroidExternalSurfaceZOrder.m3826f(i11115, companion.m3830a())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11115, companion.m3831b())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (AndroidExternalSurfaceZOrder.m3826f(i11115, companion.m3832c())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z111111111);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m3843b((SurfaceView) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                AndroidView_androidKt.m23770b(function15, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$15, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z4 = z6;
                j5 = j4;
                i14 = i12;
                z12 = z7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier3;
                final boolean z26 = z4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3844b(Composer composer2, int i20) {
                        AndroidExternalSurface_androidKt.m3834b(modifier10, z26, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m3844b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        z5 = z3;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i6 |= i11;
        }
        if ((i6 & 74899) == 74898) {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i17 != 0) {
                    z4 = true;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM23641a = IntSize.INSTANCE.m23641a();
                }
                if (i7 != 0) {
                    iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                }
                z6 = z4;
                if (i9 != 0) {
                    i12 = iM3830a;
                    z7 = false;
                } else {
                    z7 = z5;
                    i12 = iM3830a;
                }
            } else {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i17 != 0) {
                    z4 = true;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM23641a = IntSize.INSTANCE.m23641a();
                }
                if (i7 != 0) {
                    iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                }
                z6 = z4;
                if (i9 != 0) {
                    i12 = iM3830a;
                    z7 = false;
                } else {
                    z7 = z5;
                    i12 = iM3830a;
                }
            }
            i13 = i6;
            j4 = jM23641a;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
            }
            androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
            if ((458752 & i13) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final SurfaceView invoke(Context context) {
                        SurfaceView surfaceView = new SurfaceView(context);
                        Function1 function16 = function1;
                        AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                        function16.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final SurfaceView invoke(Context context) {
                        SurfaceView surfaceView = new SurfaceView(context);
                        Function1 function16 = function1;
                        AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                        function16.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function1 function16 = (Function1) objMo14909L;
            AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$16 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                /* JADX INFO: renamed from: b */
                public final void m3842b(SurfaceView surfaceView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3842b((SurfaceView) obj);
                    return Unit.f175455a;
                }
            };
            if (((i13 & 896) ^ 384) <= 256) {
            }
            if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z111111112 = z13 | z9;
            if ((i13 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z111111112 | z10 | ((57344 & i13) == 16384);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z11) {
                final boolean z111111113 = z6;
                final int i11115 = i12;
                final boolean z111111114 = z7;
                objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3843b(SurfaceView surfaceView) {
                        if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                        }
                        surfaceView.getHolder().setFormat(z111111113 ? -1 : -3);
                        int i11116 = i11115;
                        AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                        if (AndroidExternalSurfaceZOrder.m3826f(i11116, companion.m3830a())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11116, companion.m3831b())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11116, companion.m3832c())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z111111114);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3843b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final boolean z111111115 = z6;
                final int i11116 = i12;
                final boolean z111111116 = z7;
                objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3843b(SurfaceView surfaceView) {
                        if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                        }
                        surfaceView.getHolder().setFormat(z111111115 ? -1 : -3);
                        int i11117 = i11116;
                        AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                        if (AndroidExternalSurfaceZOrder.m3826f(i11117, companion.m3830a())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11117, companion.m3831b())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11117, companion.m3832c())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z111111116);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3843b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            AndroidView_androidKt.m23770b(function16, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$16, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z4 = z6;
            j5 = j4;
            i14 = i12;
            z12 = z7;
        } else {
            composerMo14944y.mo14912O();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i17 != 0) {
                    z4 = true;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM23641a = IntSize.INSTANCE.m23641a();
                }
                if (i7 != 0) {
                    iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                }
                z6 = z4;
                if (i9 != 0) {
                    i12 = iM3830a;
                    z7 = false;
                } else {
                    z7 = z5;
                    i12 = iM3830a;
                }
            } else {
                if (i16 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i17 != 0) {
                    z4 = true;
                }
                if ((i5 & 4) != 0) {
                    i6 &= -897;
                    jM23641a = IntSize.INSTANCE.m23641a();
                }
                if (i7 != 0) {
                    iM3830a = AndroidExternalSurfaceZOrder.INSTANCE.m3830a();
                }
                z6 = z4;
                if (i9 != 0) {
                    i12 = iM3830a;
                    z7 = false;
                } else {
                    z7 = z5;
                    i12 = iM3830a;
                }
            }
            i13 = i6;
            j4 = jM23641a;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
            }
            androidExternalSurfaceStateM3836d = m3836d(composerMo14944y, 0);
            if ((458752 & i13) == 131072) {
                z8 = true;
            } else {
                z8 = false;
            }
            zMo14911N = z8 | composerMo14944y.mo14911N(androidExternalSurfaceStateM3836d);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final SurfaceView invoke(Context context) {
                        SurfaceView surfaceView = new SurfaceView(context);
                        Function1 function17 = function1;
                        AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                        function17.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<Context, SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final SurfaceView invoke(Context context) {
                        SurfaceView surfaceView = new SurfaceView(context);
                        Function1 function17 = function1;
                        AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateM3836d;
                        function17.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            Function1 function17 = (Function1) objMo14909L;
            AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$17 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                /* JADX INFO: renamed from: b */
                public final void m3842b(SurfaceView surfaceView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m3842b((SurfaceView) obj);
                    return Unit.f175455a;
                }
            };
            if (((i13 & 896) ^ 384) <= 256) {
            }
            if ((i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z111111117 = z13 | z9;
            if ((i13 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z111111117 | z10 | ((57344 & i13) == 16384);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z11) {
                final boolean z111111118 = z6;
                final int i11117 = i12;
                final boolean z111111119 = z7;
                objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3843b(SurfaceView surfaceView) {
                        if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                        }
                        surfaceView.getHolder().setFormat(z111111118 ? -1 : -3);
                        int i11118 = i11117;
                        AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                        if (AndroidExternalSurfaceZOrder.m3826f(i11118, companion.m3830a())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11118, companion.m3831b())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11118, companion.m3832c())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z111111119);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3843b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final boolean z1111111110 = z6;
                final int i11118 = i12;
                final boolean z1111111111 = z7;
                objMo14909L2 = new Function1<SurfaceView, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m3843b(SurfaceView surfaceView) {
                        if (IntSize.m23635e(j4, IntSize.INSTANCE.m23641a())) {
                            surfaceView.getHolder().setSizeFromLayout();
                        } else {
                            surfaceView.getHolder().setFixedSize(IntSize.m23637g(j4), IntSize.m23636f(j4));
                        }
                        surfaceView.getHolder().setFormat(z1111111110 ? -1 : -3);
                        int i11119 = i11118;
                        AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.INSTANCE;
                        if (AndroidExternalSurfaceZOrder.m3826f(i11119, companion.m3830a())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11119, companion.m3831b())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (AndroidExternalSurfaceZOrder.m3826f(i11119, companion.m3832c())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z1111111111);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m3843b((SurfaceView) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            AndroidView_androidKt.m23770b(function17, modifier3, androidExternalSurface_androidKt$AndroidExternalSurface$17, null, (Function1) objMo14909L2, composerMo14944y, ((i13 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 384, 8);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z4 = z6;
            j5 = j4;
            i14 = i12;
            z12 = z7;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier3;
            final boolean z27 = z4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m3844b(Composer composer2, int i20) {
                    AndroidExternalSurface_androidKt.m3834b(modifier11, z27, j5, i14, z12, function1, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m3844b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final AndroidEmbeddedExternalSurfaceState m3835c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1057437053, i3, -1, "androidx.compose.foundation.rememberAndroidEmbeddedExternalSurfaceState (AndroidExternalSurface.android.kt:383)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer));
            composer.mo14902E(compositionScopedCoroutineScopeCanceller);
            objMo14909L = compositionScopedCoroutineScopeCanceller;
        }
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new AndroidEmbeddedExternalSurfaceState(coroutineScope);
            composer.mo14902E(objMo14909L2);
        }
        AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = (AndroidEmbeddedExternalSurfaceState) objMo14909L2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return androidEmbeddedExternalSurfaceState;
    }

    /* JADX INFO: renamed from: d */
    private static final AndroidExternalSurfaceState m3836d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-873615933, i3, -1, "androidx.compose.foundation.rememberAndroidExternalSurfaceState (AndroidExternalSurface.android.kt:189)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer));
            composer.mo14902E(compositionScopedCoroutineScopeCanceller);
            objMo14909L = compositionScopedCoroutineScopeCanceller;
        }
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new AndroidExternalSurfaceState(coroutineScope);
            composer.mo14902E(objMo14909L2);
        }
        AndroidExternalSurfaceState androidExternalSurfaceState = (AndroidExternalSurfaceState) objMo14909L2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return androidExternalSurfaceState;
    }
}
