package com.afollestad.materialdialogs.internal.list;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.CompoundButtonCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.list.DialogListExtKt;
import com.afollestad.materialdialogs.utils.ColorsKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012_\u0012\u0004\u0012\u00020\u0004\u0012U\u0012S\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005j\u0002`\u000f0\u0003J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%R$\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\"\u0010'\"\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010'R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010,R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00108\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105Rs\u0010?\u001aS\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005j\u0002`\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, m150671d2 = {"Lcom/afollestad/materialdialogs/internal/list/MultiChoiceDialogAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/afollestad/materialdialogs/internal/list/MultiChoiceViewHolder;", "Lcom/afollestad/materialdialogs/internal/list/DialogAdapter;", "", "Lkotlin/Function3;", "Lcom/afollestad/materialdialogs/MaterialDialog;", "Lkotlin/ParameterName;", "name", "dialog", "", "indices", "", "items", "", "Lcom/afollestad/materialdialogs/list/MultiChoiceListener;", "", "index", "h", "(I)V", "Landroid/view/ViewGroup;", "parent", "viewType", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/ViewGroup;I)Lcom/afollestad/materialdialogs/internal/list/MultiChoiceViewHolder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "i", "(Lcom/afollestad/materialdialogs/internal/list/MultiChoiceViewHolder;I)V", "", "", "payloads", "j", "(Lcom/afollestad/materialdialogs/internal/list/MultiChoiceViewHolder;ILjava/util/List;)V", "e", "()V", "value", "[I", "l", "([I)V", "currentSelection", "disabledIndices", "Lcom/afollestad/materialdialogs/MaterialDialog;", "m", "Ljava/util/List;", "getItems$core", "()Ljava/util/List;", "setItems$core", "(Ljava/util/List;)V", "", C13832nb.f102296q, "Z", "waitForActionButton", "o", "allowEmptySelection", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function3;", "getSelection$core", "()Lkotlin/jvm/functions/Function3;", "setSelection$core", "(Lkotlin/jvm/functions/Function3;)V", "selection", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class MultiChoiceDialogAdapter extends RecyclerView.Adapter<MultiChoiceViewHolder> implements DialogAdapter<CharSequence, Function3<? super MaterialDialog, ? super int[], ? super List<? extends CharSequence>, ? extends Unit>> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int[] currentSelection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int[] disabledIndices;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private MaterialDialog dialog;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private List items;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final boolean waitForActionButton;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final boolean allowEmptySelection;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Function3 selection;

    /* JADX INFO: renamed from: l */
    private final void m43468l(int[] iArr) {
        int[] iArr2 = this.currentSelection;
        this.currentSelection = iArr;
        for (int i3 : iArr2) {
            if (!ArraysKt.m150974f0(iArr, i3)) {
                notifyItemChanged(i3, UncheckPayload.f50815a);
            }
        }
        for (int i4 : iArr) {
            if (!ArraysKt.m150974f0(iArr2, i4)) {
                notifyItemChanged(i4, CheckPayload.f50782a);
            }
        }
    }

    @Override // com.afollestad.materialdialogs.internal.list.DialogAdapter
    /* JADX INFO: renamed from: e */
    public void mo43459e() {
        if (!this.allowEmptySelection) {
            if (this.currentSelection.length == 0) {
                return;
            }
        }
        List list = this.items;
        int[] iArr = this.currentSelection;
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArr) {
            arrayList.add(list.get(i3));
        }
        Function3 function3 = this.selection;
        if (function3 != null) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX INFO: renamed from: h */
    public final void m43469h(int index) {
        boolean z2;
        List listF1 = ArraysKt.m150933F1(this.currentSelection);
        if (listF1.contains(Integer.valueOf(index))) {
            listF1.remove(Integer.valueOf(index));
        } else {
            listF1.add(Integer.valueOf(index));
        }
        m43468l(CollectionsKt.m151135n1(listF1));
        if (this.waitForActionButton && DialogActionExtKt.m43431c(this.dialog)) {
            MaterialDialog materialDialog = this.dialog;
            WhichButton whichButton = WhichButton.POSITIVE;
            if (!this.allowEmptySelection) {
                z2 = this.currentSelection.length == 0 ? false : true;
            }
            DialogActionExtKt.m43432d(materialDialog, whichButton, z2);
            return;
        }
        List list = this.items;
        int[] iArr = this.currentSelection;
        ArrayList arrayList = new ArrayList();
        for (int i3 : iArr) {
            arrayList.add(list.get(i3));
        }
        Function3 function3 = this.selection;
        if (function3 != null) {
        }
        if (!this.dialog.getAutoDismissEnabled() || DialogActionExtKt.m43431c(this.dialog)) {
            return;
        }
        this.dialog.dismiss();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MultiChoiceViewHolder holder, int position) {
        Intrinsics.m151745k(holder, "holder");
        holder.m43475h(!ArraysKt.m150974f0(this.disabledIndices, position));
        holder.getControlView().setChecked(ArraysKt.m150974f0(this.currentSelection, position));
        holder.getTitleView().setText((CharSequence) this.items.get(position));
        View view = holder.itemView;
        Intrinsics.m151740f(view, "holder.itemView");
        view.setBackground(DialogListExtKt.m43514a(this.dialog));
        if (this.dialog.getBodyFont() != null) {
            holder.getTitleView().setTypeface(this.dialog.getBodyFont());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(MultiChoiceViewHolder holder, int position, List payloads) {
        Intrinsics.m151745k(holder, "holder");
        Intrinsics.m151745k(payloads, "payloads");
        Object objW0 = CollectionsKt.m151152w0(payloads);
        if (Intrinsics.m151739e(objW0, CheckPayload.f50782a)) {
            holder.getControlView().setChecked(true);
        } else if (Intrinsics.m151739e(objW0, UncheckPayload.f50815a)) {
            holder.getControlView().setChecked(false);
        } else {
            super.onBindViewHolder(holder, position, payloads);
            super.onBindViewHolder(holder, position, payloads);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public MultiChoiceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151745k(parent, "parent");
        MDUtil mDUtil = MDUtil.f50860a;
        MultiChoiceViewHolder multiChoiceViewHolder = new MultiChoiceViewHolder(mDUtil.m43545f(parent, this.dialog.getWindowContext(), R.layout.f50601e), this);
        MDUtil.m43535j(mDUtil, multiChoiceViewHolder.getTitleView(), this.dialog.getWindowContext(), Integer.valueOf(R.attr.f50555i), null, 4, null);
        int[] iArrM43523e = ColorsKt.m43523e(this.dialog, new int[]{R.attr.f50557k, R.attr.f50558l}, null, 2, null);
        CompoundButtonCompat.m28656d(multiChoiceViewHolder.getControlView(), mDUtil.m43542c(this.dialog.getWindowContext(), iArrM43523e[1], iArrM43523e[0]));
        return multiChoiceViewHolder;
    }
}
