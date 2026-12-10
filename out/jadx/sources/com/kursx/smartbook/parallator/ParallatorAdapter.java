package com.kursx.smartbook.parallator;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bq\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ParallatorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/parallator/ChapterItemHolder;", "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "viewModel", "Lkotlin/Function1;", "", "", "removeListener", "Lkotlin/Function2;", "", "createFileListener", "createTextListener", "editListener", "<init>", "(Lcom/kursx/smartbook/parallator/ParallatorViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "i", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/parallator/ChapterItemHolder;", "holder", C14170v8.h.f104147L, "h", "(Lcom/kursx/smartbook/parallator/ChapterItemHolder;I)V", "getItemCount", "()I", "j", "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", CampaignEx.JSON_KEY_AD_K, "Lkotlin/jvm/functions/Function1;", "l", "Lkotlin/jvm/functions/Function2;", "m", C13832nb.f102296q, "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ParallatorAdapter extends RecyclerView.Adapter<ChapterItemHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ParallatorViewModel viewModel;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Function1 removeListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function2 createFileListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Function2 createTextListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Function2 editListener;

    public ParallatorAdapter(ParallatorViewModel viewModel, Function1 removeListener, Function2 createFileListener, Function2 createTextListener, Function2 editListener) {
        Intrinsics.m151744j(viewModel, "viewModel");
        Intrinsics.m151744j(removeListener, "removeListener");
        Intrinsics.m151744j(createFileListener, "createFileListener");
        Intrinsics.m151744j(createTextListener, "createTextListener");
        Intrinsics.m151744j(editListener, "editListener");
        this.viewModel = viewModel;
        this.removeListener = removeListener;
        this.createFileListener = createFileListener;
        this.createTextListener = createTextListener;
        this.editListener = editListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.viewModel.mo104687q().getItems().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ChapterItemHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        ChapterItem chapterItem = (ChapterItem) CollectionsKt.m151154x0(this.viewModel.mo104687q().getItems(), position + 1);
        boolean zM108755j = KotlinExtensionsKt.m108755j(chapterItem != null ? Boolean.valueOf(chapterItem.getDeleted()) : null);
        Object obj = this.viewModel.mo104687q().getItems().get(position);
        Intrinsics.m151743i(obj, "get(...)");
        holder.m104732s((ChapterItem) obj, zM108755j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ChapterItemHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new ChapterItemHolder(this.viewModel, this.removeListener, this.createFileListener, this.createTextListener, this.editListener, parent);
    }
}
