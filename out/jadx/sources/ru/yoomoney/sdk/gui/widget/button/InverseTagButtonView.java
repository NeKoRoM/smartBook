package ru.yoomoney.sdk.gui.widget.button;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatButton;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.gui.drawable.TagDrawable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/button/InverseTagButtonView;", "Landroidx/appcompat/widget/AppCompatButton;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InverseTagButtonView extends AppCompatButton {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widget.button.InverseTagButtonView$1 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "color", "Landroid/graphics/drawable/Drawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroid/graphics/drawable/Drawable;"}, m150672k = 3, m150673mv = {1, 7, 1})
    final class C269501 extends Lambda implements Function1<Integer, Drawable> {

        /* JADX INFO: renamed from: g */
        public static final C269501 f190409g = new C269501();

        C269501() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final Drawable m166409b(int i3) {
            return new TagDrawable(i3);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m166409b(((Number) obj).intValue());
        }
    }
}
