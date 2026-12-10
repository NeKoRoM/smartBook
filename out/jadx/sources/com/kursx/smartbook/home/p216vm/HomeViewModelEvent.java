package com.kursx.smartbook.home.p216vm;

import com.json.C14170v8;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.raffle.RaffleDto;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.p211db.table.NotificationEntity;
import com.kursx.smartbook.shared.UiEvent;
import com.kursx.smartbook.shared.model.C15665SB;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:!\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001!%&'()*+,-./0123456789:;<=>?@ABCDE¨\u0006F"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/shared/UiEvent;", "<init>", "()V", "OnClickExpand", "OnClickCloseFirstDayTrial", "OnClickStartFirstDayTrial", "OnClickOpenStore", "OpenLastBookmark", "RefreshBookmarksData", "OnClickCloseOnyxBanner", "OnClickOpenBooksSite", "OnClickOpenUrl", "OnClickCloseInnovation", "OnClickOpenInnovation", "OnClickCloseNotification", "OnClickParticipateRaffle", "OnClickCloseRaffle", "OnClickNotShowRaffles", "OnClickAddButton", "OnClickImport", "OnCloseImport", "OnClickUpdateApp", "OnClickSkipUpdate", "OnClickOpenBooks", "OnClickOpenNew", "OnClickOpenOnboarding", "OnClickRemoveRecommendation", "OnClickCloseApp", "OnClickOpenApp", "OnClickOpenRecommendation", "OnClickOpenBook", "OnClickOpenBookmark", "ShowPushPermission", "ClosePushPermission", "Refresh", "OnClickRate", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$ClosePushPermission;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickAddButton;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseApp;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseFirstDayTrial;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseInnovation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseNotification;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseOnyxBanner;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseRaffle;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickExpand;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickImport;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickNotShowRaffles;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenApp;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBook;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBookmark;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBooks;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBooksSite;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenInnovation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenNew;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenOnboarding;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenRecommendation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenStore;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenUrl;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickParticipateRaffle;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickRate;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickRemoveRecommendation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickSkipUpdate;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickStartFirstDayTrial;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickUpdateApp;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnCloseImport;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OpenLastBookmark;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$Refresh;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$RefreshBookmarksData;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$ShowPushPermission;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class HomeViewModelEvent implements UiEvent {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$ClosePushPermission;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ClosePushPermission extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final ClosePushPermission f110304a = new ClosePushPermission();

        private ClosePushPermission() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ClosePushPermission);
        }

        public int hashCode() {
            return -655987814;
        }

        public String toString() {
            return "ClosePushPermission";
        }
    }

    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickAddButton;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickAddButton extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickAddButton f110305a = new OnClickAddButton();

        private OnClickAddButton() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickAddButton);
        }

        public int hashCode() {
            return -804963855;
        }

        public String toString() {
            return "OnClickAddButton";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseApp;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickCloseApp extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String packageName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickCloseApp(String packageName) {
            super(null);
            Intrinsics.m151744j(packageName, "packageName");
            this.packageName = packageName;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseFirstDayTrial;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickCloseFirstDayTrial extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickCloseFirstDayTrial f110307a = new OnClickCloseFirstDayTrial();

        private OnClickCloseFirstDayTrial() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickCloseFirstDayTrial);
        }

        public int hashCode() {
            return -2028563564;
        }

        public String toString() {
            return "OnClickCloseFirstDayTrial";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseInnovation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", C14170v8.h.f104159W, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickCloseInnovation extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickCloseInnovation(String key) {
            super(null);
            Intrinsics.m151744j(key, "key");
            this.key = key;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseNotification;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/db/table/NotificationEntity;", "notification", "<init>", "(Lcom/kursx/smartbook/db/table/NotificationEntity;)V", "a", "Lcom/kursx/smartbook/db/table/NotificationEntity;", "()Lcom/kursx/smartbook/db/table/NotificationEntity;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickCloseNotification extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final NotificationEntity notification;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickCloseNotification(NotificationEntity notification) {
            super(null);
            Intrinsics.m151744j(notification, "notification");
            this.notification = notification;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final NotificationEntity getNotification() {
            return this.notification;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseOnyxBanner;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickCloseOnyxBanner extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickCloseOnyxBanner f110310a = new OnClickCloseOnyxBanner();

        private OnClickCloseOnyxBanner() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickCloseOnyxBanner);
        }

        public int hashCode() {
            return 49065568;
        }

        public String toString() {
            return "OnClickCloseOnyxBanner";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickCloseRaffle;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "raffle", "<init>", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;)V", "a", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "()Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickCloseRaffle extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final HomeAdapterItem.Raffle raffle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickCloseRaffle(HomeAdapterItem.Raffle raffle) {
            super(null);
            Intrinsics.m151744j(raffle, "raffle");
            this.raffle = raffle;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final HomeAdapterItem.Raffle getRaffle() {
            return this.raffle;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickExpand;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickExpand extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickExpand f110312a = new OnClickExpand();

        private OnClickExpand() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickExpand);
        }

        public int hashCode() {
            return -2011325284;
        }

        public String toString() {
            return "OnClickExpand";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickImport;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickImport extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickImport f110313a = new OnClickImport();

        private OnClickImport() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickImport);
        }

        public int hashCode() {
            return -1906953817;
        }

        public String toString() {
            return "OnClickImport";
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickNotShowRaffles;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickNotShowRaffles extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickNotShowRaffles f110314a = new OnClickNotShowRaffles();

        private OnClickNotShowRaffles() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickNotShowRaffles);
        }

        public int hashCode() {
            return 1021399549;
        }

        public String toString() {
            return "OnClickNotShowRaffles";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenApp;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickOpenApp extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String packageName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickOpenApp(String packageName) {
            super(null);
            Intrinsics.m151744j(packageName, "packageName");
            this.packageName = packageName;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBook;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "<init>", "(Lcom/kursx/smartbook/db/table/Bookmark;)V", "a", "Lcom/kursx/smartbook/db/table/Bookmark;", "()Lcom/kursx/smartbook/db/table/Bookmark;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickOpenBook extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Bookmark bookmark;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickOpenBook(Bookmark bookmark) {
            super(null);
            Intrinsics.m151744j(bookmark, "bookmark");
            this.bookmark = bookmark;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Bookmark getBookmark() {
            return this.bookmark;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBookmark;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "<init>", "(Lcom/kursx/smartbook/db/table/Bookmark;)V", "a", "Lcom/kursx/smartbook/db/table/Bookmark;", "()Lcom/kursx/smartbook/db/table/Bookmark;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickOpenBookmark extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Bookmark bookmark;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickOpenBookmark(Bookmark bookmark) {
            super(null);
            Intrinsics.m151744j(bookmark, "bookmark");
            this.bookmark = bookmark;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Bookmark getBookmark() {
            return this.bookmark;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBooks;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickOpenBooks extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickOpenBooks f110318a = new OnClickOpenBooks();

        private OnClickOpenBooks() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickOpenBooks);
        }

        public int hashCode() {
            return 1199297854;
        }

        public String toString() {
            return "OnClickOpenBooks";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenBooksSite;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickOpenBooksSite extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickOpenBooksSite f110319a = new OnClickOpenBooksSite();

        private OnClickOpenBooksSite() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickOpenBooksSite);
        }

        public int hashCode() {
            return -820356699;
        }

        public String toString() {
            return "OnClickOpenBooksSite";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenInnovation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", C14170v8.h.f104159W, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "url", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickOpenInnovation extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String key;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String url;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenNew;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickOpenNew extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickOpenNew f110322a = new OnClickOpenNew();

        private OnClickOpenNew() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickOpenNew);
        }

        public int hashCode() {
            return 2119692596;
        }

        public String toString() {
            return "OnClickOpenNew";
        }
    }

    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenOnboarding;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickOpenOnboarding extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickOpenOnboarding f110323a = new OnClickOpenOnboarding();

        private OnClickOpenOnboarding() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickOpenOnboarding);
        }

        public int hashCode() {
            return 1472987143;
        }

        public String toString() {
            return "OnClickOpenOnboarding";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenRecommendation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/shared/model/SB;", "sb", "<init>", "(Lcom/kursx/smartbook/shared/model/SB;)V", "a", "Lcom/kursx/smartbook/shared/model/SB;", "()Lcom/kursx/smartbook/shared/model/SB;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickOpenRecommendation extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final C15665SB sb;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickOpenRecommendation(C15665SB sb) {
            super(null);
            Intrinsics.m151744j(sb, "sb");
            this.sb = sb;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C15665SB getSb() {
            return this.sb;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenStore;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickOpenStore extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickOpenStore f110325a = new OnClickOpenStore();

        private OnClickOpenStore() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickOpenStore);
        }

        public int hashCode() {
            return 1215146869;
        }

        public String toString() {
            return "OnClickOpenStore";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickOpenUrl;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "link", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickOpenUrl extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickOpenUrl(String link) {
            super(null);
            Intrinsics.m151744j(link, "link");
            this.link = link;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickParticipateRaffle;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "raffle", "<init>", "(Lcom/kursx/smartbook/home/raffle/RaffleDto;)V", "a", "Lcom/kursx/smartbook/home/raffle/RaffleDto;", "()Lcom/kursx/smartbook/home/raffle/RaffleDto;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickParticipateRaffle extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final RaffleDto raffle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickParticipateRaffle(RaffleDto raffle) {
            super(null);
            Intrinsics.m151744j(raffle, "raffle");
            this.raffle = raffle;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RaffleDto getRaffle() {
            return this.raffle;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickRate;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "stars", "<init>", "(I)V", "a", "I", "()I", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickRate extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int stars;

        public OnClickRate(int i3) {
            super(null);
            this.stars = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getStars() {
            return this.stars;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickRemoveRecommendation;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "", "filename", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickRemoveRecommendation extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String filename;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnClickRemoveRecommendation(String filename) {
            super(null);
            Intrinsics.m151744j(filename, "filename");
            this.filename = filename;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFilename() {
            return this.filename;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickSkipUpdate;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickSkipUpdate extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickSkipUpdate f110330a = new OnClickSkipUpdate();

        private OnClickSkipUpdate() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickSkipUpdate);
        }

        public int hashCode() {
            return -1114334166;
        }

        public String toString() {
            return "OnClickSkipUpdate";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickStartFirstDayTrial;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickStartFirstDayTrial extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickStartFirstDayTrial f110331a = new OnClickStartFirstDayTrial();

        private OnClickStartFirstDayTrial() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickStartFirstDayTrial);
        }

        public int hashCode() {
            return -508761750;
        }

        public String toString() {
            return "OnClickStartFirstDayTrial";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnClickUpdateApp;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnClickUpdateApp extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnClickUpdateApp f110332a = new OnClickUpdateApp();

        private OnClickUpdateApp() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnClickUpdateApp);
        }

        public int hashCode() {
            return 2025624406;
        }

        public String toString() {
            return "OnClickUpdateApp";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OnCloseImport;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OnCloseImport extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OnCloseImport f110333a = new OnCloseImport();

        private OnCloseImport() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnCloseImport);
        }

        public int hashCode() {
            return 1218328087;
        }

        public String toString() {
            return "OnCloseImport";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$OpenLastBookmark;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OpenLastBookmark extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final OpenLastBookmark f110334a = new OpenLastBookmark();

        private OpenLastBookmark() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenLastBookmark);
        }

        public int hashCode() {
            return 1232187645;
        }

        public String toString() {
            return "OpenLastBookmark";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$Refresh;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class Refresh extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final Refresh f110335a = new Refresh();

        private Refresh() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Refresh);
        }

        public int hashCode() {
            return 839539540;
        }

        public String toString() {
            return "Refresh";
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$RefreshBookmarksData;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class RefreshBookmarksData extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final RefreshBookmarksData f110336a = new RefreshBookmarksData();

        private RefreshBookmarksData() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RefreshBookmarksData);
        }

        public int hashCode() {
            return 676920403;
        }

        public String toString() {
            return "RefreshBookmarksData";
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModelEvent$ShowPushPermission;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ShowPushPermission extends HomeViewModelEvent {

        /* JADX INFO: renamed from: a */
        public static final ShowPushPermission f110337a = new ShowPushPermission();

        private ShowPushPermission() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowPushPermission);
        }

        public int hashCode() {
            return -1793506611;
        }

        public String toString() {
            return "ShowPushPermission";
        }
    }

    private HomeViewModelEvent() {
    }

    public /* synthetic */ HomeViewModelEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
