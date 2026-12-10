package ru.yoomoney.sdk.kassa.payments.p472ui.view;

import android.graphics.Bitmap;
import com.json.C14170v8;
import com.squareup.picasso.Transformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.utils.icon.Bitmaps;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/view/CircleImageTransformation;", "Lcom/squareup/picasso/Transformation;", "()V", C14170v8.h.f104159W, "", "transform", "Landroid/graphics/Bitmap;", "source", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CircleImageTransformation implements Transformation {
    @Override // com.squareup.picasso.Transformation
    @NotNull
    public String key() {
        return "circleImageTransformation";
    }

    @Override // com.squareup.picasso.Transformation
    @NotNull
    public Bitmap transform(@NotNull Bitmap source) {
        Intrinsics.m151744j(source, "source");
        Bitmap bitmapM166281a = Bitmaps.m166281a(source);
        Intrinsics.m151743i(bitmapM166281a, "cropToCircle(source)");
        source.recycle();
        return bitmapM166281a;
    }
}
