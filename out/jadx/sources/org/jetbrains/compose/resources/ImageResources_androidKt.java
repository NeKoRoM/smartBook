package org.jetbrains.compose.resources;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.p005ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"", "", "resourceDensity", "targetDensity", "Landroidx/compose/ui/graphics/ImageBitmap;", "a", "([BII)Landroidx/compose/ui/graphics/ImageBitmap;", "Lorg/jetbrains/compose/resources/SvgElement;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([B)Lorg/jetbrains/compose/resources/SvgElement;", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/graphics/painter/Painter;", "c", "(Lorg/jetbrains/compose/resources/SvgElement;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/painter/Painter;", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ImageResources_androidKt {
    /* JADX INFO: renamed from: a */
    public static final ImageBitmap m163649a(byte[] bArr, int i3, int i4) {
        Intrinsics.m151744j(bArr, "<this>");
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (i3 > i4) {
            options.inDensity = i3;
            options.inTargetDensity = i4;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        Intrinsics.m151743i(bitmapDecodeByteArray, "decodeByteArray(...)");
        return AndroidImageBitmap_androidKt.m17604c(bitmapDecodeByteArray);
    }

    /* JADX INFO: renamed from: b */
    public static final SvgElement m163650b(byte[] bArr) {
        Intrinsics.m151744j(bArr, "<this>");
        throw new IllegalStateException("Android platform doesn't support SVG format.");
    }

    /* JADX INFO: renamed from: c */
    public static final Painter m163651c(SvgElement svgElement, Density density) {
        Intrinsics.m151744j(svgElement, "<this>");
        Intrinsics.m151744j(density, "density");
        throw new IllegalStateException("Android platform doesn't support SVG format.");
    }
}
