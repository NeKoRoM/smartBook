package com.yandex.div.core.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/util/ImageRepresentation;", "", "Bitmap", "PictureDrawable", "Lcom/yandex/div/core/util/ImageRepresentation$Bitmap;", "Lcom/yandex/div/core/util/ImageRepresentation$PictureDrawable;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface ImageRepresentation {

    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/util/ImageRepresentation$Bitmap;", "Lcom/yandex/div/core/util/ImageRepresentation;", "Landroid/graphics/Bitmap;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "e", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Bitmap;)I", "", "other", "", "c", "(Landroid/graphics/Bitmap;Ljava/lang/Object;)Z", "a", "Landroid/graphics/Bitmap;", "getValue", "()Landroid/graphics/Bitmap;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @JvmInline
    public static final class Bitmap implements ImageRepresentation {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final android.graphics.Bitmap value;

        private /* synthetic */ Bitmap(android.graphics.Bitmap bitmap) {
            this.value = bitmap;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Bitmap m120793a(android.graphics.Bitmap bitmap) {
            return new Bitmap(bitmap);
        }

        /* JADX INFO: renamed from: b */
        public static android.graphics.Bitmap m120794b(android.graphics.Bitmap value) {
            Intrinsics.m151744j(value, "value");
            return value;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m120795c(android.graphics.Bitmap bitmap, Object obj) {
            return (obj instanceof Bitmap) && Intrinsics.m151739e(bitmap, ((Bitmap) obj).getValue());
        }

        /* JADX INFO: renamed from: d */
        public static int m120796d(android.graphics.Bitmap bitmap) {
            return bitmap.hashCode();
        }

        /* JADX INFO: renamed from: e */
        public static String m120797e(android.graphics.Bitmap bitmap) {
            return "Bitmap(value=" + bitmap + ')';
        }

        public boolean equals(Object obj) {
            return m120795c(this.value, obj);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final /* synthetic */ android.graphics.Bitmap getValue() {
            return this.value;
        }

        public int hashCode() {
            return m120796d(this.value);
        }

        public String toString() {
            return m120797e(this.value);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/div/core/util/ImageRepresentation$PictureDrawable;", "Lcom/yandex/div/core/util/ImageRepresentation;", "Landroid/graphics/drawable/PictureDrawable;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/drawable/PictureDrawable;)Landroid/graphics/drawable/PictureDrawable;", "", "e", "(Landroid/graphics/drawable/PictureDrawable;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/drawable/PictureDrawable;)I", "", "other", "", "c", "(Landroid/graphics/drawable/PictureDrawable;Ljava/lang/Object;)Z", "a", "Landroid/graphics/drawable/PictureDrawable;", "getValue", "()Landroid/graphics/drawable/PictureDrawable;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @JvmInline
    public static final class PictureDrawable implements ImageRepresentation {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final android.graphics.drawable.PictureDrawable value;

        private /* synthetic */ PictureDrawable(android.graphics.drawable.PictureDrawable pictureDrawable) {
            this.value = pictureDrawable;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ PictureDrawable m120799a(android.graphics.drawable.PictureDrawable pictureDrawable) {
            return new PictureDrawable(pictureDrawable);
        }

        /* JADX INFO: renamed from: b */
        public static android.graphics.drawable.PictureDrawable m120800b(android.graphics.drawable.PictureDrawable value) {
            Intrinsics.m151744j(value, "value");
            return value;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m120801c(android.graphics.drawable.PictureDrawable pictureDrawable, Object obj) {
            return (obj instanceof PictureDrawable) && Intrinsics.m151739e(pictureDrawable, ((PictureDrawable) obj).getValue());
        }

        /* JADX INFO: renamed from: d */
        public static int m120802d(android.graphics.drawable.PictureDrawable pictureDrawable) {
            return pictureDrawable.hashCode();
        }

        /* JADX INFO: renamed from: e */
        public static String m120803e(android.graphics.drawable.PictureDrawable pictureDrawable) {
            return "PictureDrawable(value=" + pictureDrawable + ')';
        }

        public boolean equals(Object obj) {
            return m120801c(this.value, obj);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final /* synthetic */ android.graphics.drawable.PictureDrawable getValue() {
            return this.value;
        }

        public int hashCode() {
            return m120802d(this.value);
        }

        public String toString() {
            return m120803e(this.value);
        }
    }
}
