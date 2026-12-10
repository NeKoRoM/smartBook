package com.google.android.gms.games;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.google.android.gms.games.event.EventBuffer;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes9.dex */
public interface EventsClient {
    void increment(@NonNull String str, @IntRange int i3);

    @NonNull
    Task<AnnotatedData<EventBuffer>> load(boolean z2);

    @NonNull
    Task<AnnotatedData<EventBuffer>> loadByIds(boolean z2, @NonNull String... strArr);
}
