package ru.yoomoney.sdk.kassa.payments.p472ui.view;

import com.squareup.picasso.RequestCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000¨\u0006\u0002"}, m150671d2 = {"cropToCircle", "Lcom/squareup/picasso/RequestCreator;", "library_metricaRealRelease"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PicassoExtensionsKt {
    @NotNull
    public static final RequestCreator cropToCircle(@NotNull RequestCreator requestCreator) {
        Intrinsics.m151744j(requestCreator, "<this>");
        RequestCreator requestCreatorM119639j = requestCreator.m119639j(new CircleImageTransformation());
        Intrinsics.m151743i(requestCreatorM119639j, "transform(CircleImageTransformation())");
        return requestCreatorM119639j;
    }
}
