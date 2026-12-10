package ru.yoomoney.sdk.gui.widget.headline;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.button.TagButtonView;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0001\u001bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R.\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000e¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryLinkTagView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryLinkTagView$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnClickListener", "(Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryLinkTagView$OnClickListener;)V", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/CharSequence;", "getTag", "()Ljava/lang/CharSequence;", "setTag", "(Ljava/lang/CharSequence;)V", "tag", "Landroidx/appcompat/widget/AppCompatTextView;", "getLinkView", "()Landroidx/appcompat/widget/AppCompatTextView;", "linkView", "Lru/yoomoney/sdk/gui/widget/button/TagButtonView;", "getTagView", "()Lru/yoomoney/sdk/gui/widget/button/TagButtonView;", "tagView", "getLink", "setLink", "link", "OnClickListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class HeadlinePrimaryLinkTagView extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private CharSequence tag;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/headline/HeadlinePrimaryLinkTagView$OnClickListener;", "", "", "a", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface OnClickListener {
        /* JADX INFO: renamed from: a */
        void m166433a();

        /* JADX INFO: renamed from: b */
        void m166434b();
    }

    private final AppCompatTextView getLinkView() {
        View viewFindViewById = findViewById(R.id.f189870L);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.link)");
        return (AppCompatTextView) viewFindViewById;
    }

    private final TagButtonView getTagView() {
        View viewFindViewById = findViewById(R.id.f189900h0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.tag)");
        return (TagButtonView) viewFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m166431p(OnClickListener listener, View view) {
        Intrinsics.m151744j(listener, "$listener");
        listener.m166433a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m166432q(OnClickListener listener, View view) {
        Intrinsics.m151744j(listener, "$listener");
        listener.m166434b();
    }

    @NotNull
    public final CharSequence getLink() {
        CharSequence text = getLinkView().getText();
        Intrinsics.m151743i(text, "linkView.text");
        return text;
    }

    @Override // android.view.View
    @Nullable
    public final CharSequence getTag() {
        return getTagView().getText();
    }

    public final void setLink(@NotNull CharSequence value) {
        Intrinsics.m151744j(value, "value");
        getLinkView().setText(value);
    }

    public final void setOnClickListener(@NotNull final OnClickListener listener) {
        Intrinsics.m151744j(listener, "listener");
        setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widget.headline.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeadlinePrimaryLinkTagView.m166431p(listener, view);
            }
        });
        getTagView().setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widget.headline.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeadlinePrimaryLinkTagView.m166432q(listener, view);
            }
        });
    }

    public final void setTag(@Nullable CharSequence charSequence) {
        Unit unit;
        this.tag = charSequence;
        TagButtonView tagView = getTagView();
        if (charSequence != null) {
            ViewExtensions.m166279i(tagView);
            tagView.setText(charSequence);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(tagView);
        }
    }
}
