package com.kursx.smartbook.chapters;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.chapters.ChaptersMvpPresenter;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001b\"\u0004\b \u0010!R2\u0010+\u001a\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010(\"\u0004\b)\u0010*R2\u0010-\u001a\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010'\u001a\u0004\b&\u0010(\"\u0004\b,\u0010*R2\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R2\u00106\u001a\u0012\u0012\u0004\u0012\u0002030\nj\b\u0012\u0004\u0012\u000203`\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102¨\u00067"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/ChaptersAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/chapters/ChapterViewHolder;", "Lcom/kursx/chapters/ChaptersMvpPresenter;", "Lcom/kursx/chapters/ChaptersMvpView;", "presenter", "<init>", "(Lcom/kursx/chapters/ChaptersMvpPresenter;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "chaptersPath", "", "m", "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/util/ArrayList;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "o", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/chapters/ChapterViewHolder;", "holder", C14170v8.h.f104147L, C13832nb.f102296q, "(Lcom/kursx/smartbook/chapters/ChapterViewHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/chapters/ChaptersMvpPresenter;", CampaignEx.JSON_KEY_AD_K, "I", TtmlNode.TAG_P, "(I)V", "currentPosition", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "l", "Ljava/util/HashSet;", "()Ljava/util/HashSet;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/HashSet;)V", "readChapters", "r", "readableChapters", "Ljava/util/ArrayList;", "i", "()Ljava/util/ArrayList;", "setChaptersPath", "(Ljava/util/ArrayList;)V", "Lcom/kursx/smartbook/shared/model/ChapterConfig;", "h", "setChapters", "chapters", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChaptersAdapter extends RecyclerView.Adapter<ChapterViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ChaptersMvpPresenter presenter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private HashSet readChapters;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private HashSet readableChapters;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private ArrayList chaptersPath;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private ArrayList chapters;

    public ChaptersAdapter(ChaptersMvpPresenter presenter) {
        Intrinsics.m151744j(presenter, "presenter");
        this.presenter = presenter;
        this.readChapters = new HashSet();
        this.readableChapters = new HashSet();
        this.chaptersPath = new ArrayList();
        this.chapters = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.chapters.size();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ArrayList getChapters() {
        return this.chapters;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ArrayList getChaptersPath() {
        return this.chaptersPath;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final HashSet getReadChapters() {
        return this.readChapters;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final HashSet getReadableChapters() {
        return this.readableChapters;
    }

    /* JADX INFO: renamed from: m */
    public final void m100832m(BookEntity book, ArrayList chaptersPath) {
        ArrayList arrayList;
        Intrinsics.m151744j(book, "book");
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        this.chaptersPath = chaptersPath;
        if (chaptersPath.isEmpty()) {
            arrayList = book.m101703f().m108832f();
        } else {
            try {
                ArrayList chapters = book.m101700d(chaptersPath).getChapters();
                Intrinsics.m151741g(chapters);
                arrayList = chapters;
            } catch (Throwable th) {
                LoggerKt.m108355b(th, CollectionsKt.m151091E0(chaptersPath, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, ". ", 0, null, null, 58, null) + book.m101718w());
                arrayList = new ArrayList();
            }
        }
        this.chapters = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ChapterViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        Object obj = this.chapters.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        holder.m100752h((ChapterConfig) obj, this, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ChapterViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new ChapterViewHolder(parent, this.presenter);
    }

    /* JADX INFO: renamed from: p */
    public final void m100835p(int i3) {
        this.currentPosition = i3;
    }

    /* JADX INFO: renamed from: q */
    public final void m100836q(HashSet hashSet) {
        Intrinsics.m151744j(hashSet, "<set-?>");
        this.readChapters = hashSet;
    }

    /* JADX INFO: renamed from: r */
    public final void m100837r(HashSet hashSet) {
        Intrinsics.m151744j(hashSet, "<set-?>");
        this.readableChapters = hashSet;
    }
}
