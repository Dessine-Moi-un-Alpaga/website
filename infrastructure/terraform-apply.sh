#!/usr/bin/env sh

terraform init
terraform plan

if [ "$?" = "2" ]
then
  terraform apply
fi
