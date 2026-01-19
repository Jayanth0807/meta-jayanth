DESCRIPTION = "Simple Hello World CMake Application"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI= "file://usr2.c \
	  file://CMakeLists.txt"

S = "${WORKDIR}"

inherit cmake

