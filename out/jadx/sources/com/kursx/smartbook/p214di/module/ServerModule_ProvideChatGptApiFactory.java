package com.kursx.smartbook.p214di.module;

import com.kursx.smartbook.server.p220ai.gpt.ChatGptApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ServerModule_ProvideChatGptApiFactory implements Factory<ChatGptApi> {

    /* JADX INFO: loaded from: classes3.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ServerModule_ProvideChatGptApiFactory f108435a = new ServerModule_ProvideChatGptApiFactory();
    }

    /* JADX INFO: renamed from: b */
    public static ChatGptApi m102010b() {
        return (ChatGptApi) Preconditions.m143820e(ServerModule.f108425a.m101996e());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChatGptApi get() {
        return m102010b();
    }
}
