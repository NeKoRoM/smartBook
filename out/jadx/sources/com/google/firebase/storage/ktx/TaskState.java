package com.google.firebase.storage.ktx;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/google/firebase/storage/ktx/TaskState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "InProgress", "Paused", "com.google.firebase-firebase-storage"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class TaskState<T> {

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/google/firebase/storage/ktx/TaskState$InProgress;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/google/firebase/storage/ktx/TaskState;", "com.google.firebase-firebase-storage"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Deprecated
    public static final class InProgress<T> extends TaskState<T> {
    }

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/google/firebase/storage/ktx/TaskState$Paused;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/google/firebase/storage/ktx/TaskState;", "com.google.firebase-firebase-storage"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Deprecated
    public static final class Paused<T> extends TaskState<T> {
    }
}
