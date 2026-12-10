package com.kursx.smartbook.settings.translators.p221vm;

import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.shared.UiEffect;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "Lcom/kursx/smartbook/shared/UiEffect;", "<init>", "()V", "ShowStoreActivity", "ShowStoreActivityForOffline", "ShowStoreActivityForAutoTranslation", "NotifyDataSetChanged", "ShowToken", "OpenBrowser", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$NotifyDataSetChanged;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$OpenBrowser;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowStoreActivity;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowStoreActivityForAutoTranslation;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowStoreActivityForOffline;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowToken;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class TranslatorsViewModelEffect implements UiEffect {

    /* JADX INFO: loaded from: classes4.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$NotifyDataSetChanged;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class NotifyDataSetChanged extends TranslatorsViewModelEffect {

        /* JADX INFO: renamed from: a */
        public static final NotifyDataSetChanged f117117a = new NotifyDataSetChanged();

        private NotifyDataSetChanged() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotifyDataSetChanged);
        }

        public int hashCode() {
            return -597933962;
        }

        public String toString() {
            return "NotifyDataSetChanged";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$OpenBrowser;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "", "link", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenBrowser extends TranslatorsViewModelEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenBrowser(String link) {
            super(null);
            Intrinsics.m151744j(link, "link");
            this.link = link;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowStoreActivity;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowStoreActivity extends TranslatorsViewModelEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String productId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowStoreActivity(String productId) {
            super(null);
            Intrinsics.m151744j(productId, "productId");
            this.productId = productId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowStoreActivityForAutoTranslation;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ShowStoreActivityForAutoTranslation extends TranslatorsViewModelEffect {

        /* JADX INFO: renamed from: a */
        public static final ShowStoreActivityForAutoTranslation f117120a = new ShowStoreActivityForAutoTranslation();

        private ShowStoreActivityForAutoTranslation() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowStoreActivityForAutoTranslation);
        }

        public int hashCode() {
            return 853959739;
        }

        public String toString() {
            return "ShowStoreActivityForAutoTranslation";
        }
    }

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowStoreActivityForOffline;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ShowStoreActivityForOffline extends TranslatorsViewModelEffect {

        /* JADX INFO: renamed from: a */
        public static final ShowStoreActivityForOffline f117121a = new ShowStoreActivityForOffline();

        private ShowStoreActivityForOffline() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowStoreActivityForOffline);
        }

        public int hashCode() {
            return 1102942620;
        }

        public String toString() {
            return "ShowStoreActivityForOffline";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect$ShowToken;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEffect;", "", "withDialog", "<init>", "(Z)V", "a", "Z", "()Z", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowToken extends TranslatorsViewModelEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final boolean withDialog;

        public ShowToken(boolean z2) {
            super(null);
            this.withDialog = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getWithDialog() {
            return this.withDialog;
        }
    }

    private TranslatorsViewModelEffect() {
    }

    public /* synthetic */ TranslatorsViewModelEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
