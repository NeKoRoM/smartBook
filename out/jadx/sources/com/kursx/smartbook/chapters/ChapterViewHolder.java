package com.kursx.smartbook.chapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.kursx.chapters.ChaptersMvpPresenter;
import com.kursx.smartbook.chapters.databinding.ItemChapterBinding;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.model.ChapterConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/ChapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/chapters/ChaptersMvpPresenter;", "Lcom/kursx/chapters/ChaptersMvpView;", "presenter", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/chapters/ChaptersMvpPresenter;)V", "Lcom/kursx/smartbook/shared/model/ChapterConfig;", "chapter", "Lcom/kursx/smartbook/chapters/ChaptersAdapter;", "adapter", "", "j", "(Lcom/kursx/smartbook/shared/model/ChapterConfig;Lcom/kursx/smartbook/chapters/ChaptersAdapter;)Z", "i", "", C14170v8.h.f104147L, "", "h", "(Lcom/kursx/smartbook/shared/model/ChapterConfig;Lcom/kursx/smartbook/chapters/ChaptersAdapter;I)V", "Lcom/kursx/smartbook/chapters/databinding/ItemChapterBinding;", "l", "Lcom/kursx/smartbook/chapters/databinding/ItemChapterBinding;", "binding", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChapterViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ItemChapterBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterViewHolder(ViewGroup parent, final ChaptersMvpPresenter presenter) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f106788e, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(presenter, "presenter");
        ItemChapterBinding itemChapterBindingM100870a = ItemChapterBinding.m100870a(this.itemView);
        Intrinsics.m151743i(itemChapterBindingM100870a, "bind(...)");
        this.binding = itemChapterBindingM100870a;
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChapterViewHolder.m100749g(this.f106815b, presenter, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m100749g(ChapterViewHolder chapterViewHolder, ChaptersMvpPresenter chaptersMvpPresenter, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(chapterViewHolder);
        if (numM108801v != null) {
            chaptersMvpPresenter.mo99275a(numM108801v.intValue());
        }
    }

    /* JADX INFO: renamed from: i */
    private final boolean m100750i(ChapterConfig chapter, ChaptersAdapter adapter) {
        if (!chapter.m108848h() || m100751j(chapter, adapter)) {
            return CollectionsKt.m151126j0(adapter.getReadableChapters(), chapter.getChapterPath());
        }
        ArrayList<ChapterConfig> arrayListM108844d = chapter.getChapters();
        Intrinsics.m151741g(arrayListM108844d);
        if ((arrayListM108844d instanceof Collection) && arrayListM108844d.isEmpty()) {
            return false;
        }
        for (ChapterConfig chapterConfig : arrayListM108844d) {
            if (m100750i(chapterConfig, adapter) || m100751j(chapterConfig, adapter)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m100751j(ChapterConfig chapter, ChaptersAdapter adapter) {
        if (!chapter.m108848h()) {
            return CollectionsKt.m151126j0(adapter.getReadChapters(), chapter.getChapterPath());
        }
        ArrayList arrayListM108844d = chapter.getChapters();
        Intrinsics.m151741g(arrayListM108844d);
        if ((arrayListM108844d instanceof Collection) && arrayListM108844d.isEmpty()) {
            return true;
        }
        Iterator it = arrayListM108844d.iterator();
        while (it.hasNext()) {
            if (!m100751j((ChapterConfig) it.next(), adapter)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m100752h(ChapterConfig chapter, ChaptersAdapter adapter, int position) {
        Intrinsics.m151744j(chapter, "chapter");
        Intrinsics.m151744j(adapter, "adapter");
        this.binding.f106850g.setText(chapter.m108842b(position));
        this.binding.f106849f.setText(chapter.getChapterDescription());
        if (m100750i(chapter, adapter)) {
            ImageView bookmark = this.binding.f106845b;
            Intrinsics.m151743i(bookmark, "bookmark");
            ViewExtensionsKt.m108797r(bookmark);
            adapter.m100835p(position);
        } else {
            ImageView bookmark2 = this.binding.f106845b;
            Intrinsics.m151743i(bookmark2, "bookmark");
            ViewExtensionsKt.m108795p(bookmark2);
        }
        boolean zM100751j = m100751j(chapter, adapter);
        ImageView completed = this.binding.f106846c;
        Intrinsics.m151743i(completed, "completed");
        completed.setVisibility(zM100751j ? 0 : 8);
        ImageView next = this.binding.f106848e;
        Intrinsics.m151743i(next, "next");
        next.setVisibility(!zM100751j ? 0 : 8);
        TextView subtitle = this.binding.f106849f;
        Intrinsics.m151743i(subtitle, "subtitle");
        String strM108841a = chapter.getChapterDescription();
        subtitle.setVisibility(strM108841a == null || strM108841a.length() == 0 ? 8 : 0);
    }
}
