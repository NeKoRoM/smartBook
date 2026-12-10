package com.yandex.div.core;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.PictureDrawable;
import android.util.Base64;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.util.ImageRepresentation;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.util.UiThreadHandler;
import com.yandex.div.logging.Severity;
import com.yandex.div.svg.SvgDecoder;
import java.io.ByteArrayInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001a\u001a\u00020\u0019*\u00020\u000eH\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001d\u001a\u00020\u001c*\u00020\u0014H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0017¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"R\"\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006$"}, m150671d2 = {"Lcom/yandex/div/core/DecodeBase64ImageTask;", "Ljava/lang/Runnable;", "", "rawBase64string", "", "synchronous", "Lkotlin/Function1;", "Lcom/yandex/div/core/util/ImageRepresentation;", "", "onDecoded", "<init>", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "", "bytes", "Landroid/graphics/Bitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([B)Landroid/graphics/Bitmap;", "base64string", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/graphics/drawable/PictureDrawable;", "e", "([B)Landroid/graphics/drawable/PictureDrawable;", "g", "(Ljava/lang/String;)Z", "Lcom/yandex/div/core/util/ImageRepresentation$Bitmap;", "c", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Lcom/yandex/div/core/util/ImageRepresentation$PictureDrawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/drawable/PictureDrawable;)Landroid/graphics/drawable/PictureDrawable;", "run", "()V", "Ljava/lang/String;", "Z", "Lkotlin/jvm/functions/Function1;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DecodeBase64ImageTask implements Runnable {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String rawBase64string;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean synchronous;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 onDecoded;

    public DecodeBase64ImageTask(String rawBase64string, boolean z2, Function1 onDecoded) {
        Intrinsics.m151744j(rawBase64string, "rawBase64string");
        Intrinsics.m151744j(onDecoded, "onDecoded");
        this.rawBase64string = rawBase64string;
        this.synchronous = z2;
        this.onDecoded = onDecoded;
    }

    /* JADX INFO: renamed from: b */
    private final PictureDrawable m119936b(PictureDrawable pictureDrawable) {
        return ImageRepresentation.PictureDrawable.m120800b(pictureDrawable);
    }

    /* JADX INFO: renamed from: c */
    private final Bitmap m119937c(Bitmap bitmap) {
        return ImageRepresentation.Bitmap.m120794b(bitmap);
    }

    /* JADX INFO: renamed from: d */
    private final Bitmap m119938d(byte[] bytes) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        try {
            return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        } catch (IllegalArgumentException unused) {
            KLog kLog = KLog.f135483a;
            if (!kLog.m123249a(Severity.ERROR)) {
                return null;
            }
            kLog.m123250b(6, "Div", "Problem with decoding base-64 preview image occurred");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final PictureDrawable m119939e(byte[] bytes) {
        return new SvgDecoder(false, 1, null).m124451a(new ByteArrayInputStream(bytes));
    }

    /* JADX INFO: renamed from: f */
    private final String m119940f(String base64string) {
        if (!StringsKt.m157971R(base64string, "data:", false, 2, null)) {
            return base64string;
        }
        String strSubstring = base64string.substring(StringsKt.m158033j0(base64string, ',', 0, false, 6, null) + 1);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m119941g(String base64string) {
        return StringsKt.m157971R(base64string, "data:image/svg", false, 2, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] bytes = Base64.decode(m119940f(this.rawBase64string), 0);
            final ImageRepresentation imageRepresentationM120793a = null;
            if (m119941g(this.rawBase64string)) {
                Intrinsics.m151743i(bytes, "bytes");
                PictureDrawable pictureDrawableM119939e = m119939e(bytes);
                PictureDrawable pictureDrawableM119936b = pictureDrawableM119939e != null ? m119936b(pictureDrawableM119939e) : null;
                if (pictureDrawableM119936b != null) {
                    imageRepresentationM120793a = ImageRepresentation.PictureDrawable.m120799a(pictureDrawableM119936b);
                }
            } else {
                Intrinsics.m151743i(bytes, "bytes");
                Bitmap bitmapM119938d = m119938d(bytes);
                Bitmap bitmapM119937c = bitmapM119938d != null ? m119937c(bitmapM119938d) : null;
                if (bitmapM119937c != null) {
                    imageRepresentationM120793a = ImageRepresentation.Bitmap.m120793a(bitmapM119937c);
                }
            }
            if (this.synchronous) {
                this.onDecoded.invoke(imageRepresentationM120793a);
            } else {
                UiThreadHandler.f135722a.m123564e(new Function0<Unit>() { // from class: com.yandex.div.core.DecodeBase64ImageTask.run.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168475invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168475invoke() {
                        DecodeBase64ImageTask.this.onDecoded.invoke(imageRepresentationM120793a);
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            KLog kLog = KLog.f135483a;
            if (kLog.m123249a(Severity.ERROR)) {
                kLog.m123250b(6, "Div", "Bad base-64 image preview");
            }
        }
    }
}
