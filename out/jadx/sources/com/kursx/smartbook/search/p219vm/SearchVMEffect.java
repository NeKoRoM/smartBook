package com.kursx.smartbook.search.p219vm;

import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.search.SearchItem;
import com.kursx.smartbook.shared.UiEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEffect;", "Lcom/kursx/smartbook/shared/UiEffect;", "<init>", "()V", "ItemFound", "Error", "ShowProgress", "HideProgress", "Lcom/kursx/smartbook/search/vm/SearchVMEffect$Error;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect$HideProgress;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect$ItemFound;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect$ShowProgress;", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class SearchVMEffect implements UiEffect {

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEffect$Error;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect;", "Lcom/kursx/smartbook/db/BookException;", "error", "<init>", "(Lcom/kursx/smartbook/db/BookException;)V", "a", "Lcom/kursx/smartbook/db/BookException;", "()Lcom/kursx/smartbook/db/BookException;", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Error extends SearchVMEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final BookException error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(BookException error) {
            super(null);
            Intrinsics.m151744j(error, "error");
            this.error = error;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final BookException getError() {
            return this.error;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEffect$HideProgress;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect;", "<init>", "()V", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class HideProgress extends SearchVMEffect {

        /* JADX INFO: renamed from: a */
        public static final HideProgress f114372a = new HideProgress();

        private HideProgress() {
            super(null);
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEffect$ItemFound;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect;", "Lcom/kursx/smartbook/search/SearchItem;", "item", "<init>", "(Lcom/kursx/smartbook/search/SearchItem;)V", "a", "Lcom/kursx/smartbook/search/SearchItem;", "()Lcom/kursx/smartbook/search/SearchItem;", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ItemFound extends SearchVMEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SearchItem item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemFound(SearchItem item) {
            super(null);
            Intrinsics.m151744j(item, "item");
            this.item = item;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SearchItem getItem() {
            return this.item;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEffect$ShowProgress;", "Lcom/kursx/smartbook/search/vm/SearchVMEffect;", "<init>", "()V", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowProgress extends SearchVMEffect {

        /* JADX INFO: renamed from: a */
        public static final ShowProgress f114374a = new ShowProgress();

        private ShowProgress() {
            super(null);
        }
    }

    private SearchVMEffect() {
    }

    public /* synthetic */ SearchVMEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
