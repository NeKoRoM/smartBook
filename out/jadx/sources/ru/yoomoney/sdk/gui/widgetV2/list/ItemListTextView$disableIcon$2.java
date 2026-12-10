package ru.yoomoney.sdk.gui.widgetV2.list;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/graphics/drawable/Drawable;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ItemListTextView$disableIcon$2 extends Lambda implements Function0<Drawable> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Context f190770g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ItemListTextView f190771h;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Drawable invoke() {
        Drawable drawableM875b = AppCompatResources.m875b(this.f190770g, R.drawable.f189848g);
        if (drawableM875b == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ItemListTextView itemListTextView = this.f190771h;
        Intrinsics.m151743i(drawableM875b, "");
        DrawableExtensions.m166259a(drawableM875b, itemListTextView.disableColor);
        Intrinsics.m151743i(drawableM875b, "requireNotNull(AppCompat…t(disableColor)\n        }");
        return drawableM875b;
    }
}
