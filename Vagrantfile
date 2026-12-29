# -*- mode: ruby -*-
# vi: set ft=ruby :

# All Vagrant configuration is done below. The "2" in Vagrant.configure
# configures the configuration version (we support older styles for
# backwards compatibility). Please don't change it unless you know what
# you're doing.
Vagrant.configure("2") do |config|
  # The most common configuration options are documented and commented below.
  # For a complete reference, please see the online documentation at
  # https://docs.vagrantup.com.

  # Every Vagrant development environment requires a box. You can search for
  # boxes at https://vagrantcloud.com/search.
  config.vm.box = "ubuntu/jammy64"
  config.vm.box_version = "20241002.0.0"

  # Задаємо статичну IP-адресу для віртуальної машини (Host-Only Private Network).
  # Це дозволить нам звертатися до неї з основного комп'ютера.
  config.vm.network "private_network", ip: "192.168.56.50"
  # Виділяємо ресурси (Minikube та Argo CD потребують пам'яті)
  config.vm.provider "virtualbox" do |vb|
    vb.name = "GitOps-Demo-VM"
    vb.memory = "4096" # 4 ГБ оперативної пам'яті
    vb.cpus = 2        # 2 ядра процесора
  end
  # Використовуємо локальний Ansible (Vagrant сам встановить Ansible на Ubuntu)
  config.vm.provision "ansible_local" do |ansible|
    ansible.playbook = "setup-env.yml"
    ansible.become = true # Виконувати від імені sudo
  end
end
