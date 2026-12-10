package com.kursx.smartbook.files;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.view.SwipeLayout;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR'\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u001dj\b\u0012\u0004\u0012\u00020\u0016`\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010!R4\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\u001f\u0010'\"\u0004\b(\u0010)¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/files/FilesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/files/FileViewHolder;", "Lcom/kursx/smartbook/files/FilesPresenter;", "Lcom/kursx/smartbook/files/FilesMvpView;", "presenter", "<init>", "(Lcom/kursx/smartbook/files/FilesPresenter;)V", "", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "", "m", "(Lcom/kursx/smartbook/files/FileViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", C13832nb.f102296q, "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/files/FileViewHolder;", "pos", "Lcom/kursx/smartbook/files/FileItem;", "i", "(I)Lcom/kursx/smartbook/files/FileItem;", "j", "Lcom/kursx/smartbook/files/FilesPresenter;", "getPresenter", "()Lcom/kursx/smartbook/files/FilesPresenter;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "items", "Lkotlin/Function2;", "Landroid/content/Context;", "l", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "o", "(Lkotlin/jvm/functions/Function2;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class FilesAdapter extends RecyclerView.Adapter<FileViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final FilesPresenter presenter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ArrayList items;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Function2 listener;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f109600a;

        static {
            int[] iArr = new int[FileItem.Type.values().length];
            try {
                iArr[FileItem.Type.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileItem.Type.DIR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FileItem.Type.FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f109600a = iArr;
        }
    }

    public FilesAdapter(FilesPresenter presenter) {
        Intrinsics.m151744j(presenter, "presenter");
        this.presenter = presenter;
        this.items = new ArrayList();
        this.listener = new Function2() { // from class: com.kursx.smartbook.files.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FilesAdapter.m102951l(((Integer) obj).intValue(), (Context) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m102951l(int i3, Context context) {
        Intrinsics.m151744j(context, "<unused var>");
        return Unit.f175455a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* JADX INFO: renamed from: i */
    public final FileItem m102952i(int pos) {
        if (pos < this.items.size()) {
            return (FileItem) this.items.get(pos);
        }
        return null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final ArrayList getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Function2 getListener() {
        return this.listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(FileViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        Object obj = this.items.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        FileItem fileItem = (FileItem) obj;
        int i3 = WhenMappings.f109600a[fileItem.getType().ordinal()];
        if (i3 == 1) {
            holder.getImage().setImageResource(R.mipmap.f109628c);
        } else if (i3 == 2) {
            holder.getImage().setImageResource(R.mipmap.f109626a);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = R.mipmap.f109627b;
            if (StringExtensionsKt.m108763b(fileItem.getName(), FileExtension.SB, FileExtension.SB2)) {
                i4 = com.kursx.smartbook.res.R.drawable.f114258r;
            }
            holder.getImage().setImageResource(i4);
        }
        if (fileItem.getType() != FileItem.Type.UP && ((FilesMvpView) this.presenter.mo108887s()).mo102940e()) {
            holder.getSwipeLayout().m109018k(SwipeLayout.DragEdge.Right, holder.getDelete());
        } else {
            holder.getSwipeLayout().setRightSwipeEnabled(false);
        }
        holder.getName().setText(fileItem.getName());
        holder.getFilesNumber().setText(fileItem.getData());
        holder.getChangeDate().setText(fileItem.getDate());
        holder.getSwipeLayout().m109019m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public FileViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        return new FileViewHolder((FilesMvpView) this.presenter.mo108887s(), parent);
    }

    /* JADX INFO: renamed from: o */
    public final void m102957o(Function2 function2) {
        Intrinsics.m151744j(function2, "<set-?>");
        this.listener = function2;
    }
}
