package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.geometry.Rect;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005J\u001a\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005J\"\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\u00020\u001e8&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010&\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0014\u0010)\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006*À\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/layout/LayoutCoordinates;", "", "Landroidx/compose/ui/geometry/Offset;", "relativeToScreen", "m", "(J)J", "relativeToWindow", "Q", "relativeToLocal", "x", "C", "sourceCoordinates", "relativeToSource", "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "", "includeMotionFrameOfReference", "t", "(Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "clipBounds", "Landroidx/compose/ui/geometry/Rect;", "y", "(Landroidx/compose/ui/layout/LayoutCoordinates;Z)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/graphics/Matrix;", "matrix", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "Z", "([F)V", "Landroidx/compose/ui/unit/IntSize;", "a", "()J", "size", "B", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "parentLayoutCoordinates", "M", "parentCoordinates", "P", "()Z", "isAttached", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface LayoutCoordinates {

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: B */
    LayoutCoordinates mo19643B();

    /* JADX INFO: renamed from: C */
    long mo19644C(long relativeToLocal);

    /* JADX INFO: renamed from: K */
    long mo19645K(LayoutCoordinates sourceCoordinates, long relativeToSource);

    /* JADX INFO: renamed from: M */
    LayoutCoordinates mo19646M();

    /* JADX INFO: renamed from: P */
    boolean mo19647P();

    /* JADX INFO: renamed from: Q */
    long mo19648Q(long relativeToWindow);

    /* JADX INFO: renamed from: T */
    void mo19649T(LayoutCoordinates sourceCoordinates, float[] matrix);

    /* JADX INFO: renamed from: Z */
    void mo19650Z(float[] matrix);

    /* JADX INFO: renamed from: a */
    long mo19651a();

    /* JADX INFO: renamed from: m */
    long mo19652m(long relativeToScreen);

    /* JADX INFO: renamed from: t */
    long mo19653t(LayoutCoordinates sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference);

    /* JADX INFO: renamed from: x */
    long mo19654x(long relativeToLocal);

    /* JADX INFO: renamed from: y */
    Rect mo19655y(LayoutCoordinates sourceCoordinates, boolean clipBounds);
}
