package com.arkivanov.essenty.lifecycle;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0002\f\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "callbacks", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;)V", "a", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "getState", "()Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "state", "Callbacks", "State", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface Lifecycle {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "", "onCreate", "", "onDestroy", C14170v8.h.f104201t0, C14170v8.h.f104203u0, "onStart", "onStop", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public interface Callbacks {

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class DefaultImpls {
            /* JADX INFO: renamed from: a */
            public static void m55124a(Callbacks callbacks) {
            }

            /* JADX INFO: renamed from: b */
            public static void m55125b(Callbacks callbacks) {
            }

            /* JADX INFO: renamed from: c */
            public static void m55126c(Callbacks callbacks) {
            }

            /* JADX INFO: renamed from: d */
            public static void m55127d(Callbacks callbacks) {
            }

            /* JADX INFO: renamed from: e */
            public static void m55128e(Callbacks callbacks) {
            }

            /* JADX INFO: renamed from: f */
            public static void m55129f(Callbacks callbacks) {
            }
        }

        void onCreate();

        void onDestroy();

        void onPause();

        void onResume();

        void onStart();

        void onStop();
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public enum State {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;


        /* JADX INFO: renamed from: i */
        private static final /* synthetic */ EnumEntries f61785i = EnumEntriesKt.m151454a(m55130a());
    }

    /* JADX INFO: renamed from: a */
    void mo54881a(Callbacks callbacks);

    /* JADX INFO: renamed from: b */
    void mo54882b(Callbacks callbacks);

    State getState();
}
