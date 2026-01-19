DESCRIPTION = "Simple Hello World Application from GIT repository"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

#SRC_URI = "git://github.com/Jayanth0807/samplerepo.git;protocol=https"
SRC_URI = "git:///shared_data/jayanth/samplerepo;protocol=file \
	   file://0001-modified.patch"

SRCREV = "${AUTOREV}"

S= "${WORKDIR}/git"


do_compile() {

	${CC} hello.c -o mygithello ${LDFLAGS}
}

do_install() {

	install -d ${D}${bindir}
	install -m 0755 mygithello ${D}${bindir}

}

