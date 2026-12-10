package com.kursx.smartbook.settings.p222vm.effect;

import androidx.compose.runtime.internal.StabilityInferred;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C13474fc;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.table.BookEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "Lcom/kursx/smartbook/settings/vm/effect/SettingsUiEffect;", "<init>", "()V", "ItemChanged", "OpenLink", "OpenAppSettings", "ShowOfflineDialog", "OpenStore", "OpenEmphasisManager", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$ItemChanged;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenAppSettings;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenEmphasisManager;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenLink;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenStore;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$ShowOfflineDialog;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class BookSettingsEffect implements SettingsUiEffect {

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$ItemChanged;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "", "a", "I", "()I", C14170v8.h.f104147L, "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ItemChanged extends BookSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenAppSettings;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OpenAppSettings extends BookSettingsEffect {

        /* JADX INFO: renamed from: a */
        public static final OpenAppSettings f117155a = new OpenAppSettings();

        private OpenAppSettings() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenAppSettings);
        }

        public int hashCode() {
            return 775122416;
        }

        public String toString() {
            return "OpenAppSettings";
        }
    }

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenEmphasisManager;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "Lcom/kursx/smartbook/db/table/BookEntity;", "book", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "a", "Lcom/kursx/smartbook/db/table/BookEntity;", "()Lcom/kursx/smartbook/db/table/BookEntity;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenEmphasisManager extends BookSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final BookEntity book;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenEmphasisManager(BookEntity book) {
            super(null);
            Intrinsics.m151744j(book, "book");
            this.book = book;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final BookEntity getBook() {
            return this.book;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenLink;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "", "link", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenLink extends BookSettingsEffect {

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

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$OpenStore;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "", AppLovinEventTypes.USER_VIEWED_PRODUCT, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenStore extends BookSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String product;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenStore(String product) {
            super(null);
            Intrinsics.m151744j(product, "product");
            this.product = product;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getProduct() {
            return this.product;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect$ShowOfflineDialog;", "Lcom/kursx/smartbook/settings/vm/effect/BookSettingsEffect;", "", C13474fc.c.f100190b, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowOfflineDialog extends BookSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String fileName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowOfflineDialog(String fileName) {
            super(null);
            Intrinsics.m151744j(fileName, "fileName");
            this.fileName = fileName;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }
    }

    private BookSettingsEffect() {
    }

    public /* synthetic */ BookSettingsEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
