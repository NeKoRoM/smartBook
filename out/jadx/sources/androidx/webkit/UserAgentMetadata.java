package androidx.webkit;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public final class UserAgentMetadata {

    /* JADX INFO: renamed from: a */
    private final List f48306a;

    /* JADX INFO: renamed from: b */
    private final String f48307b;

    /* JADX INFO: renamed from: c */
    private final String f48308c;

    /* JADX INFO: renamed from: d */
    private final String f48309d;

    /* JADX INFO: renamed from: e */
    private final String f48310e;

    /* JADX INFO: renamed from: f */
    private final String f48311f;

    /* JADX INFO: renamed from: g */
    private boolean f48312g;

    /* JADX INFO: renamed from: h */
    private int f48313h;

    /* JADX INFO: renamed from: i */
    private boolean f48314i;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class BrandVersion {

        /* JADX INFO: renamed from: a */
        private final String f48315a;

        /* JADX INFO: renamed from: b */
        private final String f48316b;

        /* JADX INFO: renamed from: c */
        private final String f48317c;

        /* JADX INFO: loaded from: classes13.dex */
        public static final class Builder {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BrandVersion)) {
                return false;
            }
            BrandVersion brandVersion = (BrandVersion) obj;
            return Objects.equals(this.f48315a, brandVersion.f48315a) && Objects.equals(this.f48316b, brandVersion.f48316b) && Objects.equals(this.f48317c, brandVersion.f48317c);
        }

        public int hashCode() {
            return Objects.hash(this.f48315a, this.f48316b, this.f48317c);
        }

        public String toString() {
            return this.f48315a + StringUtils.COMMA + this.f48316b + StringUtils.COMMA + this.f48317c;
        }
    }

    public static final class Builder {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserAgentMetadata)) {
            return false;
        }
        UserAgentMetadata userAgentMetadata = (UserAgentMetadata) obj;
        return this.f48312g == userAgentMetadata.f48312g && this.f48313h == userAgentMetadata.f48313h && this.f48314i == userAgentMetadata.f48314i && Objects.equals(this.f48306a, userAgentMetadata.f48306a) && Objects.equals(this.f48307b, userAgentMetadata.f48307b) && Objects.equals(this.f48308c, userAgentMetadata.f48308c) && Objects.equals(this.f48309d, userAgentMetadata.f48309d) && Objects.equals(this.f48310e, userAgentMetadata.f48310e) && Objects.equals(this.f48311f, userAgentMetadata.f48311f);
    }

    public int hashCode() {
        return Objects.hash(this.f48306a, this.f48307b, this.f48308c, this.f48309d, this.f48310e, this.f48311f, Boolean.valueOf(this.f48312g), Integer.valueOf(this.f48313h), Boolean.valueOf(this.f48314i));
    }
}
