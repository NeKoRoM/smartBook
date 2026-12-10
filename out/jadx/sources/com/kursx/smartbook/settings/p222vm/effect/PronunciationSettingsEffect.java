package com.kursx.smartbook.settings.p222vm.effect;

import androidx.compose.runtime.internal.StabilityInferred;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect;", "Lcom/kursx/smartbook/settings/vm/effect/SettingsUiEffect;", "<init>", "()V", "ItemChanged", "ShowStore", "ShowVoicesActivity", "AdvancedSettingsActivity", "OpenLink", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$AdvancedSettingsActivity;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$ItemChanged;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$OpenLink;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$ShowStore;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$ShowVoicesActivity;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class PronunciationSettingsEffect implements SettingsUiEffect {

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$AdvancedSettingsActivity;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class AdvancedSettingsActivity extends PronunciationSettingsEffect {

        /* JADX INFO: renamed from: a */
        public static final AdvancedSettingsActivity f117160a = new AdvancedSettingsActivity();

        private AdvancedSettingsActivity() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AdvancedSettingsActivity);
        }

        public int hashCode() {
            return 179979104;
        }

        public String toString() {
            return "AdvancedSettingsActivity";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$ItemChanged;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect;", "", "a", "I", "()I", C14170v8.h.f104147L, "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ItemChanged extends PronunciationSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$OpenLink;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect;", "", "link", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenLink extends PronunciationSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenLink(String link) {
            super(null);
            Intrinsics.m151744j(link, "link");
            this.link = link;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$ShowStore;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect;", "", AppLovinEventTypes.USER_VIEWED_PRODUCT, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowStore extends PronunciationSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String product;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowStore(String product) {
            super(null);
            Intrinsics.m151744j(product, "product");
            this.product = product;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getProduct() {
            return this.product;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect$ShowVoicesActivity;", "Lcom/kursx/smartbook/settings/vm/effect/PronunciationSettingsEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ShowVoicesActivity extends PronunciationSettingsEffect {

        /* JADX INFO: renamed from: a */
        public static final ShowVoicesActivity f117164a = new ShowVoicesActivity();

        private ShowVoicesActivity() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowVoicesActivity);
        }

        public int hashCode() {
            return 1166776281;
        }

        public String toString() {
            return "ShowVoicesActivity";
        }
    }

    private PronunciationSettingsEffect() {
    }

    public /* synthetic */ PronunciationSettingsEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
