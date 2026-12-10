package com.google.firebase.platforminfo;

/* JADX INFO: loaded from: classes14.dex */
final class AutoValue_LibraryVersion extends LibraryVersion {

    /* JADX INFO: renamed from: a */
    private final String f91830a;

    /* JADX INFO: renamed from: b */
    private final String f91831b;

    AutoValue_LibraryVersion(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f91830a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f91831b = str2;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    /* JADX INFO: renamed from: b */
    public String mo86367b() {
        return this.f91830a;
    }

    @Override // com.google.firebase.platforminfo.LibraryVersion
    /* JADX INFO: renamed from: c */
    public String mo86368c() {
        return this.f91831b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LibraryVersion)) {
            return false;
        }
        LibraryVersion libraryVersion = (LibraryVersion) obj;
        return this.f91830a.equals(libraryVersion.mo86367b()) && this.f91831b.equals(libraryVersion.mo86368c());
    }

    public int hashCode() {
        return ((this.f91830a.hashCode() ^ 1000003) * 1000003) ^ this.f91831b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f91830a + ", version=" + this.f91831b + "}";
    }
}
