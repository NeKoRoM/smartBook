package com.kursx.smartbook.server.response;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/server/response/AiTranscriptionResponse;", "", "", "transcription", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AiTranscriptionResponse {

    @SerializedName("transcription")
    @NotNull
    private final String transcription;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }
}
