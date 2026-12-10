package org.jetbrains.compose.resources;

import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ImageCache;", "", "Bitmap", "Svg", "Vector", "Lorg/jetbrains/compose/resources/ImageCache$Bitmap;", "Lorg/jetbrains/compose/resources/ImageCache$Svg;", "Lorg/jetbrains/compose/resources/ImageCache$Vector;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
interface ImageCache {

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ImageCache$Bitmap;", "Lorg/jetbrains/compose/resources/ImageCache;", "Landroidx/compose/ui/graphics/ImageBitmap;", "bitmap", "<init>", "(Landroidx/compose/ui/graphics/ImageBitmap;)V", "a", "Landroidx/compose/ui/graphics/ImageBitmap;", "()Landroidx/compose/ui/graphics/ImageBitmap;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Bitmap implements ImageCache {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ImageBitmap bitmap;

        public Bitmap(ImageBitmap bitmap) {
            Intrinsics.m151744j(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ImageBitmap getBitmap() {
            return this.bitmap;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ImageCache$Svg;", "Lorg/jetbrains/compose/resources/ImageCache;", "Landroidx/compose/ui/graphics/painter/Painter;", "painter", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;)V", "a", "Landroidx/compose/ui/graphics/painter/Painter;", "()Landroidx/compose/ui/graphics/painter/Painter;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Svg implements ImageCache {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Painter painter;

        public Svg(Painter painter) {
            Intrinsics.m151744j(painter, "painter");
            this.painter = painter;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Painter getPainter() {
            return this.painter;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ImageCache$Vector;", "Lorg/jetbrains/compose/resources/ImageCache;", "Landroidx/compose/ui/graphics/vector/ImageVector;", "vector", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;)V", "a", "Landroidx/compose/ui/graphics/vector/ImageVector;", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Vector implements ImageCache {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ImageVector vector;

        public Vector(ImageVector vector) {
            Intrinsics.m151744j(vector, "vector");
            this.vector = vector;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ImageVector getVector() {
            return this.vector;
        }
    }
}
