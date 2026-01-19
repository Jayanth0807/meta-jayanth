DESCRIPTION = "Recipe for a Makefile"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"


SRC_URI = "file://userprog.c \
           file://Makefile"

S = "${WORKDIR}"

do_compile() {

	bberror "Fatal Error"
	bbnote  "compilation started"
	bbdebug 1 "debugging enabled level 1"
	 
	bbnote  "compilation terminated"
}

do_install() {

	bbwarn "installation started"
	install -d ${D}${bindir}
	install -m 0755 userprog ${D}${bindir}
	bbwarn "installation completed"

}
