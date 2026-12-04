let
  pkgs = import <nixpkgs> {
    config = {
      allowUnfree = true;
      android_sdk.accept_license = true;
    };
  };

  buildToolsVersion = "35.0.0";

  android = pkgs.androidenv.composeAndroidPackages {
    platformVersions = [ "29" "30" "35" ];
    buildToolsVersions = [ buildToolsVersion ];

    includeEmulator = true;
    includeSystemImages = true;

    systemImageTypes = [ "default" "android-tv" ];
    abiVersions = [ "x86" "x86_64" ];

    includeNDK = false;
    includeCmake = false;
    includeSources = false;
  };

  sdk = android.androidsdk;
  sdkRoot = "${sdk}/libexec/android-sdk";

in pkgs.mkShell {
  name = "SonicCommander";

  packages = with pkgs; [
    jdk21
    kotlin
    gradle
    sdk
  ];

  JAVA_HOME = "${pkgs.jdk21.home}";
  ANDROID_HOME = sdkRoot;
  ANDROID_SDK_ROOT = sdkRoot;

  GRADLE_OPTS = "-Dorg.gradle.project.android.aapt2FromMavenOverride=${sdkRoot}/build-tools/${buildToolsVersion}/aapt2";

  shellHook = ''
    echo "SonicCommander development environment"
  '';
}
