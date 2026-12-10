package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public enum RemovalCause {
    EXPLICIT { // from class: com.google.common.cache.RemovalCause.1
        @Override // com.google.common.cache.RemovalCause
        /* JADX INFO: renamed from: b */
        boolean mo79584b() {
            return false;
        }
    },
    REPLACED { // from class: com.google.common.cache.RemovalCause.2
        @Override // com.google.common.cache.RemovalCause
        /* JADX INFO: renamed from: b */
        boolean mo79584b() {
            return false;
        }
    },
    COLLECTED { // from class: com.google.common.cache.RemovalCause.3
        @Override // com.google.common.cache.RemovalCause
        /* JADX INFO: renamed from: b */
        boolean mo79584b() {
            return true;
        }
    },
    EXPIRED { // from class: com.google.common.cache.RemovalCause.4
        @Override // com.google.common.cache.RemovalCause
        /* JADX INFO: renamed from: b */
        boolean mo79584b() {
            return true;
        }
    },
    SIZE { // from class: com.google.common.cache.RemovalCause.5
        @Override // com.google.common.cache.RemovalCause
        /* JADX INFO: renamed from: b */
        boolean mo79584b() {
            return true;
        }
    };

    /* JADX INFO: renamed from: b */
    abstract boolean mo79584b();
}
