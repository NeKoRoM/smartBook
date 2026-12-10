package com.google.common.reflect;

import com.google.common.base.Splitter;
import java.io.File;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
public final class ClassPath {

    /* JADX INFO: renamed from: a */
    private static final Logger f88153a = Logger.getLogger(ClassPath.class.getName());

    /* JADX INFO: renamed from: b */
    private static final Splitter f88154b = Splitter.m79338i(" ").m79341e();

    /* JADX INFO: loaded from: classes6.dex */
    public static final class ClassInfo extends ResourceInfo {

        /* JADX INFO: renamed from: c */
        private final String f88155c;

        @Override // com.google.common.reflect.ClassPath.ResourceInfo
        public String toString() {
            return this.f88155c;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class LocationInfo {

        /* JADX INFO: renamed from: a */
        final File f88156a;

        /* JADX INFO: renamed from: b */
        private final ClassLoader f88157b;

        public boolean equals(Object obj) {
            if (!(obj instanceof LocationInfo)) {
                return false;
            }
            LocationInfo locationInfo = (LocationInfo) obj;
            return this.f88156a.equals(locationInfo.f88156a) && this.f88157b.equals(locationInfo.f88157b);
        }

        public int hashCode() {
            return this.f88156a.hashCode();
        }

        public String toString() {
            return this.f88156a.toString();
        }
    }

    public static class ResourceInfo {

        /* JADX INFO: renamed from: a */
        private final String f88158a;

        /* JADX INFO: renamed from: b */
        final ClassLoader f88159b;

        public boolean equals(Object obj) {
            if (!(obj instanceof ResourceInfo)) {
                return false;
            }
            ResourceInfo resourceInfo = (ResourceInfo) obj;
            return this.f88158a.equals(resourceInfo.f88158a) && this.f88159b == resourceInfo.f88159b;
        }

        public int hashCode() {
            return this.f88158a.hashCode();
        }

        public String toString() {
            return this.f88158a;
        }
    }
}
