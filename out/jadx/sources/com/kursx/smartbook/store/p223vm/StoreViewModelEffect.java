package com.kursx.smartbook.store.p223vm;

import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.kursx.smartbook.shared.UiEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/store/vm/StoreViewModelEffect;", "Lcom/kursx/smartbook/shared/UiEffect;", "<init>", "()V", "ShowStoreSite", "RefreshScreen", "ShowUserDialog", "ShowSuccess", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$RefreshScreen;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$ShowStoreSite;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$ShowSuccess;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$ShowUserDialog;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class StoreViewModelEffect implements UiEffect {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$RefreshScreen;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect;", "<init>", "()V", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class RefreshScreen extends StoreViewModelEffect {

        /* JADX INFO: renamed from: a */
        public static final RefreshScreen f119480a = new RefreshScreen();

        private RefreshScreen() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$ShowStoreSite;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect;", "", AppLovinEventParameters.PRODUCT_IDENTIFIER, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowStoreSite extends StoreViewModelEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String sku;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowStoreSite(String sku) {
            super(null);
            Intrinsics.m151744j(sku, "sku");
            this.sku = sku;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSku() {
            return this.sku;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$ShowSuccess;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect;", "", AppLovinEventTypes.USER_VIEWED_PRODUCT, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowSuccess extends StoreViewModelEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String product;

        public ShowSuccess(String str) {
            super(null);
            this.product = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getProduct() {
            return this.product;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/store/vm/StoreViewModelEffect$ShowUserDialog;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect;", "<init>", "()V", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowUserDialog extends StoreViewModelEffect {

        /* JADX INFO: renamed from: a */
        public static final ShowUserDialog f119483a = new ShowUserDialog();

        private ShowUserDialog() {
            super(null);
        }
    }

    private StoreViewModelEffect() {
    }

    public /* synthetic */ StoreViewModelEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
