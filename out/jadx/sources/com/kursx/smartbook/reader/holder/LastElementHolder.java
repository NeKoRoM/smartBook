package com.kursx.smartbook.reader.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.R;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.kursx.smartbook.shared.preferences.Colors;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/LastElementHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/Colors;)V", "", "", "nextChaptersPath", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "f", "(Ljava/util/List;Lcom/kursx/smartbook/db/table/BookEntity;)V", "Landroid/widget/TextView;", "l", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", "title", "m", "getSubtitle", "subtitle", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LastElementHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final TextView title;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView subtitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LastElementHolder(ViewGroup parent, FilesManager filesManager, Preferences prefs, Colors colors) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f112861g, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(colors, "colors");
        View viewFindViewById = this.itemView.findViewById(R.id.f112842n);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.title = textView;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f112841m);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.subtitle = textView2;
        View itemView = this.itemView;
        Intrinsics.m151743i(itemView, "itemView");
        ViewExtensionsKt.m108795p(ViewExtensionsKt.m108791l(itemView, R.id.f112839l));
        textView.setGravity(1);
        textView2.setGravity(1);
        Context context = parent.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        textView2.setTextColor(colors.m108905j(context));
        Context context2 = parent.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        textView.setTextColor(colors.m108900d(context2));
        int iM108240b = DisplayManager.f117298a.m108240b(16);
        int i3 = iM108240b / 2;
        this.itemView.setPadding(iM108240b, i3, iM108240b, i3);
    }

    /* JADX INFO: renamed from: f */
    public final void m105443f(List nextChaptersPath, BookEntity bookEntity) {
        Intrinsics.m151744j(nextChaptersPath, "nextChaptersPath");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        ChapterConfig chapterConfigM101700d = bookEntity.m101700d(nextChaptersPath);
        this.title.setText(chapterConfigM101700d.m108842b(((Number) CollectionsKt.m151093G0(nextChaptersPath)).intValue()));
        String chapterDescription = chapterConfigM101700d.getChapterDescription();
        if (chapterDescription == null || chapterDescription.length() == 0) {
            this.subtitle.setText(this.itemView.getContext().getString(com.kursx.smartbook.shared.R.string.f117527H4));
        } else {
            this.subtitle.setText(chapterConfigM101700d.getChapterDescription());
        }
    }
}
