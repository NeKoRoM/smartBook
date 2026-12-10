package com.arkivanov.decompose;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0001\u0010\u0003 \u0001*\u00020\u00012\u00020\u0001:\u0002\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00018\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/arkivanov/decompose/Child;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "<init>", "()V", "a", "()Ljava/lang/Object;", "configuration", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13467f5.f100128o, "Created", "Destroyed", "Lcom/arkivanov/decompose/Child$Created;", "Lcom/arkivanov/decompose/Child$Destroyed;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public abstract class Child<C, T> {

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u0001*\n\b\u0003\u0010\u0003 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u0017\u0012\u0006\u0010\u0005\u001a\u00028\u0002\u0012\u0006\u0010\u0006\u001a\u00028\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0006\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/arkivanov/decompose/Child$Created;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/Child;", "configuration", C13467f5.f100128o, "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final /* data */ class Created<C, T> extends Child<C, T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Object configuration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final Object instance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Created(Object configuration, Object instance) {
            super(null);
            Intrinsics.m151744j(configuration, "configuration");
            Intrinsics.m151744j(instance, "instance");
            this.configuration = configuration;
            this.instance = instance;
        }

        @Override // com.arkivanov.decompose.Child
        /* JADX INFO: renamed from: a, reason: from getter */
        public Object getConfiguration() {
            return this.configuration;
        }

        @Override // com.arkivanov.decompose.Child
        /* JADX INFO: renamed from: b, reason: from getter */
        public Object getInstance() {
            return this.instance;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Created)) {
                return false;
            }
            Created created = (Created) other;
            return Intrinsics.m151739e(this.configuration, created.configuration) && Intrinsics.m151739e(this.instance, created.instance);
        }

        public int hashCode() {
            return (this.configuration.hashCode() * 31) + this.instance.hashCode();
        }

        public String toString() {
            return "Created(configuration=" + this.configuration + ", instance=" + this.instance + ')';
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000*\n\b\u0002\u0010\u0002 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/arkivanov/decompose/Child$Destroyed;", "", "C", "Lcom/arkivanov/decompose/Child;", "", "configuration", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Void;", "c", "()Ljava/lang/Void;", C13467f5.f100128o, "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final /* data */ class Destroyed<C> extends Child {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Object configuration;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Void instance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Destroyed(Object configuration) {
            super(null);
            Intrinsics.m151744j(configuration, "configuration");
            this.configuration = configuration;
        }

        @Override // com.arkivanov.decompose.Child
        /* JADX INFO: renamed from: a, reason: from getter */
        public Object getConfiguration() {
            return this.configuration;
        }

        @Override // com.arkivanov.decompose.Child
        /* JADX INFO: renamed from: c, reason: from getter */
        public Void getInstance() {
            return this.instance;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Destroyed) && Intrinsics.m151739e(this.configuration, ((Destroyed) other).configuration);
        }

        public int hashCode() {
            return this.configuration.hashCode();
        }

        public String toString() {
            return "Destroyed(configuration=" + this.configuration + ')';
        }
    }

    private Child() {
    }

    public /* synthetic */ Child(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract Object getConfiguration();

    /* JADX INFO: renamed from: b */
    public abstract Object getInstance();
}
