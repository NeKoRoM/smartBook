package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.graphics.colorspace.ColorSpace;
import androidx.compose.p005ui.graphics.colorspace.ColorSpaces;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a>\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m150671d2 = {"", "width", "height", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "config", "", "hasAlpha", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "colorSpace", "Landroidx/compose/ui/graphics/ImageBitmap;", "a", "(IIIZLandroidx/compose/ui/graphics/colorspace/ColorSpace;)Landroidx/compose/ui/graphics/ImageBitmap;", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ImageBitmapKt {
    /* JADX INFO: renamed from: a */
    public static final ImageBitmap m17958a(int i3, int i4, int i5, boolean z2, ColorSpace colorSpace) {
        return AndroidImageBitmap_androidKt.m17602a(i3, i4, i5, z2, colorSpace);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ImageBitmap m17959b(int i3, int i4, int i5, boolean z2, ColorSpace colorSpace, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            i5 = ImageBitmapConfig.INSTANCE.m17954b();
        }
        if ((i6 & 8) != 0) {
            z2 = true;
        }
        if ((i6 & 16) != 0) {
            colorSpace = ColorSpaces.f26761a.m18310w();
        }
        return m17958a(i3, i4, i5, z2, colorSpace);
    }
}
