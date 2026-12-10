package ru.yoomoney.sdk.auth.api.account.select.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.view.ItemImageRoundIconServicesView;
import ru.yoomoney.sdk.gui.widget.headline.HeadlinePrimaryLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemImageRoundDetailView;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0001B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountItem;", "Lru/yoomoney/sdk/auth/api/account/select/adapter/SelectAccountViewHolder;", "onCreate", "Lkotlin/Function0;", "", "onSelect", "Lkotlin/Function1;", "", "onMigrate", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getItemViewType", "", C14170v8.h.f104147L, "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SelectAccountAdapter extends ListAdapter<SelectAccountItem, SelectAccountViewHolder<?>> {

    @NotNull
    private final Function0<Unit> onCreate;

    @NotNull
    private final Function1<String, Unit> onMigrate;

    @NotNull
    private final Function1<String, Unit> onSelect;

    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelectAccountItemType.values().length];
            iArr[SelectAccountItemType.NEW_ACCOUNT_ITEM.ordinal()] = 1;
            iArr[SelectAccountItemType.HEADER_ITEM.ordinal()] = 2;
            iArr[SelectAccountItemType.ACCOUNT_ITEM.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SelectAccountAdapter(@NotNull Function0<Unit> onCreate, @NotNull Function1<? super String, Unit> onSelect, @NotNull Function1<? super String, Unit> onMigrate) {
        super(new SelectAccountDiffUtil());
        Intrinsics.m151744j(onCreate, "onCreate");
        Intrinsics.m151744j(onSelect, "onSelect");
        Intrinsics.m151744j(onMigrate, "onMigrate");
        this.onCreate = onCreate;
        this.onSelect = onSelect;
        this.onMigrate = onMigrate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onBindViewHolder$lambda-0, reason: not valid java name */
    public static final void m168765onBindViewHolder$lambda0(SelectAccountAdapter this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.onCreate.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onBindViewHolder$lambda-1, reason: not valid java name */
    public static final void m168766onBindViewHolder$lambda1(SelectAccountAdapter this$0, SelectAccountItem selectAccountItem, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.onMigrate.invoke(((AccountItem) selectAccountItem).getAccount().getUid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onBindViewHolder$lambda-2, reason: not valid java name */
    public static final void m168767onBindViewHolder$lambda2(SelectAccountAdapter this$0, SelectAccountItem selectAccountItem, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.onSelect.invoke(((AccountItem) selectAccountItem).getAccount().getUid());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        SelectAccountItemType selectAccountItemType;
        SelectAccountItem item = getItem(position);
        if (item instanceof NewAccountItem) {
            selectAccountItemType = SelectAccountItemType.NEW_ACCOUNT_ITEM;
        } else if (item instanceof HeaderItem) {
            selectAccountItemType = SelectAccountItemType.HEADER_ITEM;
        } else {
            if (!(item instanceof AccountItem)) {
                throw new NoWhenBranchMatchedException();
            }
            selectAccountItemType = SelectAccountItemType.ACCOUNT_ITEM;
        }
        return selectAccountItemType.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull SelectAccountViewHolder<?> holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        final SelectAccountItem item = getItem(position);
        if (item instanceof NewAccountItem) {
            ((NewAccountHolder) holder).bind((NewAccountItem) item);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.api.account.select.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectAccountAdapter.m168765onBindViewHolder$lambda0(this.f188301b, view);
                }
            });
        } else if (item instanceof HeaderItem) {
            ((HeaderHolder) holder).bind((HeaderItem) item);
        } else if (item instanceof AccountItem) {
            AccountItem accountItem = (AccountItem) item;
            ((AccountHolder) holder).bind(accountItem);
            holder.itemView.setOnClickListener(Intrinsics.m151739e(accountItem.getAccount().getMigrationRequired(), Boolean.TRUE) ? new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.api.account.select.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectAccountAdapter.m168766onBindViewHolder$lambda1(this.f188302b, item, view);
                }
            } : new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.api.account.select.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectAccountAdapter.m168767onBindViewHolder$lambda2(this.f188304b, item, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public SelectAccountViewHolder<?> onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        Context context = parent.getContext();
        int i3 = WhenMappings.$EnumSwitchMapping$0[SelectAccountItemType.values()[viewType].ordinal()];
        if (i3 == 1) {
            Intrinsics.m151743i(context, "context");
            return new NewAccountHolder(new ItemImageRoundDetailView(context, null, 0, 6, null));
        }
        if (i3 == 2) {
            Intrinsics.m151743i(context, "context");
            return new HeaderHolder(new HeadlinePrimaryLargeView(context, null, 0, 6, null));
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.m151743i(context, "context");
        return new AccountHolder(new ItemImageRoundIconServicesView(context, null, 0, 6, null));
    }
}
