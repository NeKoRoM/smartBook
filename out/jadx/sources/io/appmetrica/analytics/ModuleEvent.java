package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public final class ModuleEvent {

    /* JADX INFO: renamed from: a */
    private final int f162598a;

    /* JADX INFO: renamed from: b */
    private final String f162599b;

    /* JADX INFO: renamed from: c */
    private final String f162600c;

    /* JADX INFO: renamed from: d */
    private final int f162601d;

    /* JADX INFO: renamed from: e */
    private final List f162602e;

    /* JADX INFO: renamed from: f */
    private final List f162603f;

    /* JADX INFO: renamed from: g */
    private final List f162604g;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final int f162605a;

        /* JADX INFO: renamed from: b */
        private String f162606b;

        /* JADX INFO: renamed from: c */
        private String f162607c;

        /* JADX INFO: renamed from: d */
        private int f162608d;

        /* JADX INFO: renamed from: e */
        private HashMap f162609e;

        /* JADX INFO: renamed from: f */
        private HashMap f162610f;

        /* JADX INFO: renamed from: g */
        private HashMap f162611g;

        private Builder(int i3) {
            this.f162608d = 1;
            this.f162605a = i3;
        }

        /* synthetic */ Builder(int i3, int i4) {
            this(i3);
        }

        public ModuleEvent build() {
            return new ModuleEvent(this, 0);
        }

        public Builder withAttributes(@Nullable Map<String, Object> map) {
            if (map != null) {
                this.f162611g = new HashMap(map);
            }
            return this;
        }

        public Builder withEnvironment(@Nullable Map<String, Object> map) {
            if (map != null) {
                this.f162609e = new HashMap(map);
            }
            return this;
        }

        public Builder withExtras(@Nullable Map<String, byte[]> map) {
            if (map != null) {
                this.f162610f = new HashMap(map);
            }
            return this;
        }

        public Builder withName(@Nullable String str) {
            this.f162606b = str;
            return this;
        }

        public Builder withServiceDataReporterType(int i3) {
            this.f162608d = i3;
            return this;
        }

        public Builder withValue(@Nullable String str) {
            this.f162607c = str;
            return this;
        }
    }

    private ModuleEvent(Builder builder) {
        this.f162598a = builder.f162605a;
        this.f162599b = builder.f162606b;
        this.f162600c = builder.f162607c;
        this.f162601d = builder.f162608d;
        this.f162602e = CollectionUtils.getListFromMap(builder.f162609e);
        this.f162603f = CollectionUtils.getListFromMap(builder.f162610f);
        this.f162604g = CollectionUtils.getListFromMap(builder.f162611g);
    }

    /* synthetic */ ModuleEvent(Builder builder, int i3) {
        this(builder);
    }

    public static Builder newBuilder(int i3) {
        return new Builder(i3, 0);
    }

    @Nullable
    public Map<String, Object> getAttributes() {
        return CollectionUtils.getMapFromListOrNull(this.f162604g);
    }

    @Nullable
    public Map<String, Object> getEnvironment() {
        return CollectionUtils.getMapFromListOrNull(this.f162602e);
    }

    @Nullable
    public Map<String, byte[]> getExtras() {
        return CollectionUtils.getMapFromListOrNull(this.f162603f);
    }

    @Nullable
    public String getName() {
        return this.f162599b;
    }

    public int getServiceDataReporterType() {
        return this.f162601d;
    }

    public int getType() {
        return this.f162598a;
    }

    @Nullable
    public String getValue() {
        return this.f162600c;
    }

    @NonNull
    public String toString() {
        return "ModuleEvent{type=" + this.f162598a + ", name='" + this.f162599b + "', value='" + this.f162600c + "', serviceDataReporterType=" + this.f162601d + ", environment=" + this.f162602e + ", extras=" + this.f162603f + ", attributes=" + this.f162604g + '}';
    }
}
