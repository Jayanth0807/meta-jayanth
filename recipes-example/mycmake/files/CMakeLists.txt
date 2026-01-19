cmake_minimum_required(VERSION 3.22.1)
project(cmake_recipe)
add_executable(usr2 usr2.c)
install(TARGETS usr2 DESTINATION bin)
