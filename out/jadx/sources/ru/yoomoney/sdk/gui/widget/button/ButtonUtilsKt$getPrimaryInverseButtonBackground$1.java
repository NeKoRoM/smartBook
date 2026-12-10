package ru.yoomoney.sdk.gui.widget.button;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "it", "Landroid/graphics/drawable/GradientDrawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroid/graphics/drawable/GradientDrawable;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ButtonUtilsKt$getPrimaryInverseButtonBackground$1 extends Lambda implements Function1<Integer, GradientDrawable> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Context f190404g;

    /* JADX INFO: renamed from: b */
    public final GradientDrawable m166407b(int i3) {
        return ButtonUtilsKt.m166403q(this.f190404g.getResources().getDimension(R.dimen.f189838q), i3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m166407b(((Number) obj).intValue());
    }
}
