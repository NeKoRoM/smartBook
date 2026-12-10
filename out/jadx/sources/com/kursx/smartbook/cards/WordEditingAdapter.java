package com.kursx.smartbook.cards;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B-\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordEditingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/cards/TranslationViewHolder;", "Lcom/kursx/smartbook/cards/WordCreatingMvpPresenter;", "Lcom/kursx/smartbook/cards/WordCreatingMvpView;", "presenter", "", "recolor", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "editable", "<init>", "(Lcom/kursx/smartbook/cards/WordCreatingMvpPresenter;ZLcom/kursx/smartbook/shared/preferences/Colors;Z)V", "i", "()Z", "", "translation", "enabled", "context", "", "h", "(Ljava/lang/String;ZLjava/lang/String;)I", "Landroid/view/ViewGroup;", "parent", "viewType", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/cards/TranslationViewHolder;", "holder", C14170v8.h.f104147L, "", "j", "(Lcom/kursx/smartbook/cards/TranslationViewHolder;I)V", "getItemCount", "()I", "Lcom/kursx/smartbook/cards/WordCreatingMvpPresenter;", "Z", "l", "Lcom/kursx/smartbook/shared/preferences/Colors;", "m", "TranslationItem", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WordEditingAdapter extends RecyclerView.Adapter<TranslationViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final WordCreatingMvpPresenter presenter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean recolor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean editable;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0010\u001a\u0004\b\t\u0010\u0011\"\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordEditingAdapter$TranslationItem;", "Ljava/io/Serializable;", "", "checked", "", "text", "context", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "a", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "e", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class TranslationItem implements Serializable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean checked;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private String text;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private String context;

        public TranslationItem(boolean z2, String text, String context) {
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(context, "context");
            this.checked = z2;
            this.text = text;
            this.context = context;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: d */
        public final void m100739d(boolean z2) {
            this.checked = z2;
        }

        /* JADX INFO: renamed from: e */
        public final void m100740e(String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.context = str;
        }

        /* JADX INFO: renamed from: f */
        public final void m100741f(String str) {
            Intrinsics.m151744j(str, "<set-?>");
            this.text = str;
        }
    }

    public WordEditingAdapter(WordCreatingMvpPresenter presenter, boolean z2, Colors colors, boolean z3) {
        Intrinsics.m151744j(presenter, "presenter");
        Intrinsics.m151744j(colors, "colors");
        this.presenter = presenter;
        this.recolor = z2;
        this.colors = colors;
        this.editable = z3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.presenter.mo100710j().getTranslations().size();
    }

    /* JADX INFO: renamed from: h */
    public final int m100732h(String translation, boolean enabled, String context) {
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(context, "context");
        WordCreatingKit wordCreatingKitMo100710j = this.presenter.mo100710j();
        if (enabled) {
            wordCreatingKitMo100710j.getTranslations().add(0, new TranslationItem(enabled, StringExtensionsKt.m108765d(translation), context));
            return 0;
        }
        wordCreatingKitMo100710j.getTranslations().add(new TranslationItem(enabled, StringExtensionsKt.m108765d(translation), context));
        return wordCreatingKitMo100710j.getTranslations().size() - 1;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m100733i() {
        WordCreatingKit wordCreatingKitMo100710j = this.presenter.mo100710j();
        int size = wordCreatingKitMo100710j.getTranslations().size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((TranslationItem) wordCreatingKitMo100710j.getTranslations().get(i3)).getText().length() == 0 && ((TranslationItem) wordCreatingKitMo100710j.getTranslations().get(i3)).getChecked()) {
                return false;
            }
        }
        return !wordCreatingKitMo100710j.m100702b().isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TranslationViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        Object obj = this.presenter.mo100710j().getTranslations().get(position);
        Intrinsics.m151743i(obj, "get(...)");
        holder.m100602l((TranslationItem) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public TranslationViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        TranslationViewHolder translationViewHolder = new TranslationViewHolder(this.editable, (WordCreatingMvpView) this.presenter.mo108887s(), parent);
        if (this.recolor) {
            TextView textView = translationViewHolder.getView().f106599d;
            Colors colors = this.colors;
            Context context = parent.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            textView.setTextColor(colors.m108900d(context));
        }
        if (!this.editable) {
            CheckBox updateItemCheckBox = translationViewHolder.getView().f106598c;
            Intrinsics.m151743i(updateItemCheckBox, "updateItemCheckBox");
            ViewExtensionsKt.m108795p(updateItemCheckBox);
        }
        return translationViewHolder;
    }
}
