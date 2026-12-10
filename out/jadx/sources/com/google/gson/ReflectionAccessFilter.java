package com.google.gson;

import com.google.gson.internal.ReflectionAccessFilterHelper;

/* JADX INFO: loaded from: classes13.dex */
public interface ReflectionAccessFilter {

    /* JADX INFO: renamed from: com.google.gson.ReflectionAccessFilter$1 */
    class C122731 implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* JADX INFO: renamed from: a */
        public FilterResult mo87147a(Class cls) {
            return ReflectionAccessFilterHelper.m87229f(cls) ? FilterResult.BLOCK_INACCESSIBLE : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_INACCESSIBLE_JAVA";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.ReflectionAccessFilter$2 */
    /* JADX INFO: loaded from: classes14.dex */
    class C122742 implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* JADX INFO: renamed from: a */
        public FilterResult mo87147a(Class cls) {
            return ReflectionAccessFilterHelper.m87229f(cls) ? FilterResult.BLOCK_ALL : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_ALL_JAVA";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.ReflectionAccessFilter$3 */
    /* JADX INFO: loaded from: classes5.dex */
    class C122753 implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* JADX INFO: renamed from: a */
        public FilterResult mo87147a(Class cls) {
            return ReflectionAccessFilterHelper.m87226c(cls) ? FilterResult.BLOCK_ALL : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_ALL_ANDROID";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.ReflectionAccessFilter$4 */
    /* JADX INFO: loaded from: classes11.dex */
    class C122764 implements ReflectionAccessFilter {
        @Override // com.google.gson.ReflectionAccessFilter
        /* JADX INFO: renamed from: a */
        public FilterResult mo87147a(Class cls) {
            return ReflectionAccessFilterHelper.m87228e(cls) ? FilterResult.BLOCK_ALL : FilterResult.INDECISIVE;
        }

        public String toString() {
            return "ReflectionAccessFilter#BLOCK_ALL_PLATFORM";
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum FilterResult {
        ALLOW,
        INDECISIVE,
        BLOCK_INACCESSIBLE,
        BLOCK_ALL
    }

    /* JADX INFO: renamed from: a */
    FilterResult mo87147a(Class cls);
}
